package com.lib

import com.lib.model.Book
import com.lib.model.Role
import com.lib.session.UserSession
import io.ktor.client.call.*
import io.ktor.client.plugins.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.config.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.testing.*
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.encodeToJsonElement
import java.time.LocalDateTime
import kotlin.random.Random
import kotlin.reflect.typeOf

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue;

class ApplicationTest {

    //dans le cas ou une base de données postgreSql est utilisé
    private val testConfig = MapApplicationConfig(
        "ktor.environment" to "test",
        "postgres.url" to "jdbc:postgresql://localhost:5432/biblio_db",
        "postgres.user" to "postgres",
        "postgres.password" to "postgres"
    )


    @Test
    fun testRoot() = testApplication {
        environment {
            config = testConfig
        }
        application {
            module()
        }
        client.get("/").apply {
            assertEquals(HttpStatusCode.OK, status)
        }

        client.get("/register").apply {
            assertEquals(HttpStatusCode.OK, status)
        }

    }


    @Test
    fun testRegister_MissingPassword() = testApplication {
        environment {
            config = testConfig
        }
        application {
            module()
        }

        val response = client.submitForm(
            url = "/register",
            formParameters = Parameters.build {
                append("username", "user")
                append("password", "")
            }
        )
        assertEquals(HttpStatusCode.BadRequest, response.status)
        assertNotNull(response.bodyAsText().contains("Missing credentials"))

    }

    @Test
    fun testRegister_UserAlreadyExists() = testApplication {
        environment {
            config = testConfig
        }
        application {
            module()
        }

        // Enregistre d'abord un utilisateur
        client.submitForm(
            url = "/register",
            formParameters = Parameters.build {
                append("username", "existingUser")
                append("password", "password123")
            }
        )

        // Re-tente avec le même utilisateur
        val response = client.submitForm(
            url = "/register",
            formParameters = Parameters.build {
                append("username", "existingUser")
                append("password", "anotherpass")
            }
        )

        assertEquals(HttpStatusCode.Conflict, response.status)
        assertNotNull(response.bodyAsText().contains("User already exists"))
    }

    @Test
    fun testRegister_Success() = testApplication {
        environment {
            config = testConfig
        }
        application {
            module()
        }

        val response = client.submitForm(
            url = "/register",
            formParameters = Parameters.build {
                append("username", "newuser")
                append("password", "securepassword")
            }
        )

         assertEquals(HttpStatusCode.Created, response.status)
         assertNotNull(response.bodyAsText().contains("success"))

    }

    @Test
    fun testLogin() = testApplication {
        environment {
            config = testConfig
        }
        application {
            module()
        }
        client.get("/login").apply {
            assertEquals(HttpStatusCode.OK, status)
        }
    }

    @Test
    fun testLogin_Success() = testApplication {
        environment {
            config = testConfig
        }

        application {
            module()
        }
        val response = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "user")
                append("password", "user123")
            }
        )
          assertEquals(HttpStatusCode.OK, response.status)

//        assertEquals(HttpStatusCode.Found, response.status)
//        assertEquals("/displayBook", response.headers[HttpHeaders.Location])
    }

    @Test
    fun testLogin_Error() = testApplication {
        environment {
            config = testConfig
        }
        application {
            module()
        }

        val response = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "line")
                append("password", "user12533")
            }
        )
        assertEquals(HttpStatusCode.Unauthorized, response.status)


    }


    @Test
    fun testGetUserName_WithSession() = testApplication{
        environment {
            config = testConfig
        }
        application {
            module()
        }

        val usernameTest= "usertest"+Random.nextInt(0, 10000);
       //creer un compte user
        val registerResponse = client.submitForm(
            url = "/register",
            formParameters = Parameters.build {
                append("username",usernameTest )
                append("password", "user123")
            }
        )
        assertEquals(HttpStatusCode.Created, registerResponse.status)



        //se connecter avec se compte pour avoir une session  valide
        val loginResponse = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", usernameTest)
                append("password", "user123")
            }
        )
        assertEquals(HttpStatusCode.OK, loginResponse.status)


       //recuperer la valeur de la session
        val sessionCookie = loginResponse.setCookie().find { it.name == "user_session" }
        assertNotNull(sessionCookie, "Session cookie should not be null")
        println(sessionCookie)
        //recuperer le username de cet utilisateur qui a une session
        val response = client.get("/user-name") {
            cookie("user_session", sessionCookie.value)
        }

        assertEquals(HttpStatusCode.OK, response.status)

        val decodedJson = sessionCookie.value.decodeURLPart()
        val userSession = Json.decodeFromString<UserSession>(decodedJson)

        //on verifie si on a bien récupéré le cookie du user qu'on a créé
        assertEquals(usernameTest, userSession.name)
        assertEquals(Role.READER, userSession.role)
    }

    @Test
    fun testGetUserName_WithoutSession() = testApplication{
        environment {
            config = testConfig
        }
        application {
            module()
        }

        val response = client.get("/user-name")

        // On verifie que l accès est refusé
        assertEquals(HttpStatusCode.Unauthorized, response.status)
        assertNotNull(response.bodyAsText().contains("vous n avez pas de session valide"))

    }

    @Test
    fun testDisplayBookWithReaderSessionAndWithNotValidSession()= testApplication {
        environment {
            config = testConfig
        }
        application {
            module()
        }

        //se connecter avec un utilisateur valide
        val loginResponse = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "user")
                append("password", "user123")
            }
        )
        assertEquals(HttpStatusCode.OK, loginResponse.status)

        val sessionCookie = loginResponse.setCookie().find { it.name == "user_session" }
        val response = client.get("/displayBook") {
            if (sessionCookie != null) {
                cookie("user_session", sessionCookie.value)
            }
        }

         assertEquals(HttpStatusCode.OK, response.status)

        //se connecter avec un utilisateur sans compte
        val loginResponseNonValid = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "username")
                append("password", "user12356s")
            }
        )

        val sessionCookieNonValid = loginResponseNonValid.setCookie().find { it.name == "user_session" }
        val responseNonValid = client.get("/displayBook") {
            if (sessionCookieNonValid != null) {
                cookie("user_session", sessionCookieNonValid.value)
            }
        }
        assertEquals(HttpStatusCode.Unauthorized, responseNonValid.status)

    }

     @Test
     fun testLogout() = testApplication{
         environment {
             config = testConfig
         }
         application {
             module()
         }

         val loginResponse = client.submitForm(
             url = "/login",
             formParameters = Parameters.build {
                 append("username", "user")
                 append("password", "user123")
             }
         )

         val sessionCookie = loginResponse.setCookie().find { it.name == "user_session" }
         assertNotNull(sessionCookie, "Session cookie should not be null")

         val logoutResponse = client.get("/logout") {
             header(HttpHeaders.Cookie, "${sessionCookie.name}=${sessionCookie.value}")
         }
         val testApresLogoutResponse= client.get("/displayBook"){
             header(HttpHeaders.Cookie, "${sessionCookie.name}=${sessionCookie.value}")

         }
         assertEquals(HttpStatusCode.OK, testApresLogoutResponse.status)
     }

    @Test
    fun testGetBooks()= testApplication{
        environment {
            config = testConfig
        }
        application {
            module()
        }

        val loginResponse = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "admin")
                append("password", "admin123")
            }
        )
        assertEquals(HttpStatusCode.OK, loginResponse.status)
        val sessionCookie = loginResponse.setCookie().find { it.name == "user_session" }
        assertNotNull(sessionCookie, "Session cookie should not be null")

        val responseBook=client.get("/books"){
            header(HttpHeaders.Cookie, "${sessionCookie.name}=${sessionCookie.value}")
        }
        val body = responseBook.bodyAsText()

        val books: List<Book> = Json.decodeFromString(body)
        assertTrue(books.isNotEmpty())


    }

    @Test
    fun testPostBook() = testApplication{
        environment {
            config = testConfig
        }
        application {
            module()

        }



        val newBook = Book(
            title = "Le Petit prince V"+Random.nextInt(0, 10000),
            description = "A poetic tale",
            author = "Antoine de Saint-Exupéry",
            publisher = "Gallimard",
            publicationYear = 1943,
            language = "French",
            pages = 96,
            genre = "Fable",
            format = "Hardcover",
            available = true,
            createdAt = LocalDateTime.now()
        )


        val loginResponse = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "admin")
                append("password", "admin123")
            }
        )
        assertEquals(HttpStatusCode.OK, loginResponse.status)
        val sessionCookie = loginResponse.setCookie().find { it.name == "user_session" }
        assertNotNull(sessionCookie, "Session cookie should not be null")

        val response=client.post("/books") {
            contentType(ContentType.Application.Json)
            cookie("user_session", sessionCookie.value)
            setBody(Json.encodeToString(newBook))
        }
      assertEquals(HttpStatusCode.Created, response.status)

    }


    @Test
    fun testUpdateBook() = testApplication {
        environment {
            config = testConfig
        }

        application {
            module()
        }

        // Livre original
        val oldTitle = "Le Petit Prince V${Random.nextInt(0, 10000)}"
        val originalBook = Book(
            title = oldTitle,
            description = "A poetic tale",
            author = "Antoine de Saint-Exupéry",
            publisher = "Gallimard",
            publicationYear = 1943,
            language = "French",
            pages = 96,
            genre = "Fable",
            format = "Hardcover",
            available = true,
            createdAt = LocalDateTime.now()
        )


        val updatedBook = originalBook.copy(
            title = "$oldTitle - updated",
            description = "A timeless poetic story",
            pages = 120
        )

        // on se connecte en tant qu'admin
        val loginResponse = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "admin")
                append("password", "admin123")
            }
        )
        assertEquals(HttpStatusCode.OK, loginResponse.status)
        val sessionCookie = loginResponse.setCookie().find { it.name == "user_session" }
        assertNotNull(sessionCookie, "Session cookie should not be null")

        // ajoute le livre original
        client.post("/books") {
            contentType(ContentType.Application.Json)
            cookie("user_session", sessionCookie.value)
            setBody(Json.encodeToString(originalBook))
        }.apply {
            assertEquals(HttpStatusCode.Created, status)
        }

        // On met a jour le titre du livre
        client.put("/books/${oldTitle}") {
            contentType(ContentType.Application.Json)
            cookie("user_session", sessionCookie.value)
            setBody(Json.encodeToString(updatedBook))
        }.apply {
            assertEquals(HttpStatusCode.NoContent, status)
        }

        //verifier que l ancien titre n est plus là
        client.get("/books/${oldTitle}") {
            cookie("user_session", sessionCookie.value)
        }.apply {
            assertEquals(HttpStatusCode.NotFound, status)
        }

        // verifier que un livre a bien un titre qui correspond au nouveau titre
        client.get("/books/${updatedBook.title}") {
            cookie("user_session", sessionCookie.value)
        }.apply {
            assertEquals(HttpStatusCode.OK, status)
            val returnedBook = Json.decodeFromString<Book>(bodyAsText())
            assertEquals(updatedBook.title, returnedBook.title)
            assertEquals(updatedBook.description, returnedBook.description)
            assertEquals(updatedBook.pages, returnedBook.pages)
        }
    }



    @Test
    fun testDeleteBook() = testApplication {

        environment {
            config = testConfig
        }
        application {
            module()

        }

        val book = Book(
            title = "Le Petit Prince V"+Random.nextInt(0, 10000),
            description = "A poetic tale",
            author = "Antoine de Saint-Exupéry",
            publisher = "Gallimard",
            publicationYear = 1943,
            language = "French",
            pages = 96,
            genre = "Fable",
            format = "Hardcover",
            available = true,
            createdAt = LocalDateTime.now()
        )

        val loginResponse = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", "admin")
                append("password", "admin123")
            }
        )
        assertEquals(HttpStatusCode.OK, loginResponse.status)
        val sessionCookie = loginResponse.setCookie().find { it.name == "user_session" }
        assertNotNull(sessionCookie, "Session cookie should not be null")


        // ajouté un livre
        client.post("/books") {
            contentType(ContentType.Application.Json)
            cookie("user_session", sessionCookie.value)
            setBody(Json.encodeToString(book))
        }.apply {
            assertEquals(HttpStatusCode.Created, status)
        }

        //supprimé ce livre
        client.delete("/books/${book.title}") {
            cookie("user_session", sessionCookie.value)
        }.apply {
            assertEquals(HttpStatusCode.NoContent, status)
        }

        //verifier que ce livre n existe plus
        client.get("/books/${book.title}") {
            cookie("user_session", sessionCookie.value)
        }.apply {
            assertEquals(HttpStatusCode.NotFound, status)
        }
    }




}
