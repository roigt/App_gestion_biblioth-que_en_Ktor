package com.lib

import com.lib.model.Role
import com.lib.session.UserSession
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.config.*
import io.ktor.server.testing.*
import kotlinx.serialization.json.Json
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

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

//        assertEquals(HttpStatusCode.Found, response.status)
//        assertEquals("/register?error=missing_credentials", response.headers[HttpHeaders.Location])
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
//        assertEquals(HttpStatusCode.Found, response.status)
//        assertEquals("/register?error=user_exists", response.headers[HttpHeaders.Location])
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
//        assertEquals(HttpStatusCode.Found, response.status)
//        assertEquals("/register?success=true", response.headers[HttpHeaders.Location])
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

//        assertEquals(HttpStatusCode.Found, response.status)
//        assertEquals("/login?error=true", response.headers[HttpHeaders.Location])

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
       // assertEquals(HttpStatusCode.Found, registerResponse.status)


        //se connecter avec se compte pour avoir une session  valide
        val loginResponse = client.submitForm(
            url = "/login",
            formParameters = Parameters.build {
                append("username", usernameTest)
                append("password", "user123")
            }
        )
        assertEquals(HttpStatusCode.OK, loginResponse.status)

       // assertEquals(HttpStatusCode.Found, loginResponse.status)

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


}
