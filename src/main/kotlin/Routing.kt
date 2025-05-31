package com.lib

import com.lib.model.Book
import com.lib.model.Role
import com.lib.model.Users
import com.lib.model.repository.FakeUserRepository
import com.lib.model.services.BookRepository
import com.lib.session.PasswordHandler
import com.lib.session.UserSession
import freemarker.cache.ClassTemplateLoader
import io.ktor.http.*
import io.ktor.serialization.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.freemarker.*
import io.ktor.server.http.content.*
import io.ktor.server.plugins.openapi.*
import io.ktor.server.plugins.statuspages.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.server.sessions.*
import java.io.File
import javax.security.sasl.AuthenticationException


fun Application.configureRouting(userRepository: FakeUserRepository, bookRepository: BookRepository) {
    install(StatusPages) {
        exception<Throwable> { call, cause ->
            call.respondText(text = "500: $cause", status = HttpStatusCode.InternalServerError)
        }


    }

    install(FreeMarker) {
        templateLoader = ClassTemplateLoader(this::class.java.classLoader, "static")
    }




    routing {


        /**
         *
         * unprotected routes
         *
         */
        openAPI(path="openapi", swaggerFile = "openapi/documentation.yaml")
        /**
         * Display test result page
         */
        staticFiles("/tests-report", File("build/reports/tests/test")) {
        }
        get("/show-tests") {
            call.respondRedirect("/tests-report/index.html")
        }

        /**
         * Redirect to register page
         */
        get("/") {

            call.respondRedirect("/register")
        }

        /**
         * Display redirect page
         */
        get("/register") {
            call.respond(FreeMarkerContent("register.html", null))
        }

        /**
         * Create account
         */
        post("/register") {
            val params = call.receiveParameters()
            val username = params["username"]
            val password = params["password"]

            if (username.isNullOrBlank() || password.isNullOrBlank()) {
                //call.respondRedirect("/register?error=missing_credentials")
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Missing credentials"))
                return@post
            }

            if (userRepository.findUserByUsername(username) != null) {
                //call.respondRedirect("/register?error=user_exists")
                call.respond(HttpStatusCode.Conflict, mapOf("error" to "User already exists"))
                return@post
            }
            val hashedPassword = PasswordHandler.hashPassword(password)
            userRepository.addUser(Users(username, hashedPassword, Role.READER))
            call.respond(HttpStatusCode.Created, mapOf("success" to true))
            //call.respondRedirect("/register?success=true")
        }

        /**
         * Display login form
         */
        get("/login") {
            call.respond(FreeMarkerContent("login.html", null))
        }

        /**
         *
         * end of unprotected routes
         *
         */


        /**
         * list of protected routes
         */
        authenticate("auth-form") {
            post("/login") {
                val principal = call.principal<UserIdPrincipal>()!!

                val user = userRepository.findUserByUsername(principal.name)!!

                val userRole = user.role;
                call.sessions.set(UserSession(name = principal.name,role=userRole))
                call.respond(HttpStatusCode.OK, "Login success")

            }
        }

        /**
         * Authenticated routes
         */
        authenticate("auth-session") {


            /**
             * Get username
             */
            get("/user-name") {
                val userSession = call.principal<UserSession>()
                if (userSession != null) {
                    call.respond(mapOf("name" to userSession.name))
                } else {
                    call.respond(HttpStatusCode.Unauthorized, "Session not found")
                }
//                // Récupérer le username de la session utilisateur
//                val session = call.principal<UserSession>()
//
//                if (session != null) {
//
//                    val userSession = call.principal<UserSession>()
//                    if (userSession != null) {
//                        call.respond(mapOf("name" to userSession.name))
//                    } else {
//                        call.respond(HttpStatusCode.Unauthorized, "Session not found")
//                    }
//                }
            }


            /**
             * access to display Book page
             */
            get("/displayBook") {
                val session = call.principal<UserSession>()!!

                val updated = session.copy(count = session.count + 1)
                call.sessions.set(updated)

                if(session.role === Role.ADMIN) {//si  utilisateur n a pas le role Admin il ne peut pas afficher les livres avec les modificateurs
                    call.respondFile(File("src/main/resources/static/affichageLivre.html"))

                }else if(session.role == Role.READER){
                   call.respondFile(File("src/main/resources/static/readerAffichageLivre.html"))
                }


            }

            /**
             * to quit display
             */
            get("/logout") {
                call.sessions.clear<UserSession>()
                call.respondRedirect("/login")
            }


            /**
             * Factorization of routes of the form "/books/..."
             */
            route("/books"){
                /**
                 * Get all books
                 */
                get{
                    val books= bookRepository.allBooks()
                    call.respond(books)
                }

                /**
                 * Get books whose title is specified
                 */
                get("/{title}"){
                    val title = call.parameters["title"]
                    if (title==null) {
                        call.respond(HttpStatusCode.BadRequest)
                        return@get
                    }
                    val book = bookRepository.findBookByName(title)
                    if (book == null) {
                        call.respond(HttpStatusCode.NotFound)
                        return@get
                    }
                    call.respond(book)

                }

                /**
                 *    Get books whose title contains the specified character or string
                  */
                get("/title/contains/{title}") {
                    val title = call.parameters["title"]

                    if (title.isNullOrBlank()) {
                        call.respond(HttpStatusCode.BadRequest, "Title parameter is missing or blank.")
                        return@get
                    }

                    val books= bookRepository
                        .allBooks()
                        .filter { it.title.contains(title, ignoreCase = true) }

                    call.respond(books)
                }

                /**
                 * add new book
                 */
                post{
                    val session = call.principal<UserSession>()!!

                    try {
                        if(session.role === Role.ADMIN) {
                            val book = call.receive<Book>()
                            bookRepository.addBook(book)
                            call.respond(HttpStatusCode.Created)
                        }else{
                            call.respond(HttpStatusCode.Unauthorized, "Vous n'avez pas le droit d'accéder à cette fonctionnalité")
                        }

                    } catch (ex: IllegalStateException) {
                        call.respond(HttpStatusCode.BadRequest)
                    } catch (ex: JsonConvertException) {
                        call.respond(HttpStatusCode.BadRequest)
                    }

                }

                /**
                 * Update book
                 */
                put("/{old}") {
                    val oldTitle = call.parameters["old"]
                    val session = call.principal<UserSession>()!!
                    if (oldTitle.isNullOrBlank()) {
                        call.respond(HttpStatusCode.BadRequest, "Old title is missing or blank.")
                        return@put
                    }

                    val newBook = try {
                        call.receive<Book>()
                    } catch (e: Exception) {
                        call.respond(HttpStatusCode.BadRequest, "Invalid book format.")
                        return@put
                    }

                    if(session.role === Role.ADMIN) {
                        val success = bookRepository.updateBook(oldTitle, newBook)
                        if (success) {
                            call.respond(HttpStatusCode.NoContent)
                        } else {
                            call.respond(HttpStatusCode.NotFound, "Book with title '$oldTitle' not found.")
                        }
                    }else{
                        call.respond(HttpStatusCode.Unauthorized)
                    }


                }





            }


            /**
             * Delete book by title
             */
            delete("/books/{title}"){
                val title = call.parameters["title"]
                val session = call.principal<UserSession>()!!
                if (title.isNullOrBlank()) {
                    call.respond(HttpStatusCode.BadRequest, "Title parameter is missing or blank.")
                }else{
                    if(session.role === Role.ADMIN) {
                        if (bookRepository.removeBook(title)) {
                            call.respond(HttpStatusCode.NoContent)
                        } else {
                            call.respond(HttpStatusCode.NotFound)
                        }
                    }else{
                        call.respond(HttpStatusCode.Unauthorized)
                    }

                }

            }

        }

    }
}
