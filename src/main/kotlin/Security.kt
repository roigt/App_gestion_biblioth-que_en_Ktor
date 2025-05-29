package com.lib

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.lib.model.repository.FakeUserRepository
import com.lib.session.PasswordHandler
import com.lib.session.UserSession
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.auth.jwt.*
import io.ktor.server.response.*
import io.ktor.server.sessions.*

fun Application.configureSecurity(userRepository: FakeUserRepository) {
    //gestion de session users
    install(Sessions) {
        cookie<UserSession>("user_session") {
            cookie.path = "/"
            cookie.maxAgeInSeconds = 600
//            cookie.secure = true
//            cookie.extensions["SameSite"] = "None"
        }
    }

    //gestion du form auth login
    install(Authentication) {
        form("auth-form") {
            userParamName = "username"
            passwordParamName = "password"
            validate { credentials ->
                val user = userRepository.findUserByUsername(credentials.name)
                if (user != null && PasswordHandler.verifyPassword(credentials.password, user.password)) {
                    UserIdPrincipal(user.username)
                } else null
            }
            challenge {
                call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "Invalid username or password"))
               // call.respondRedirect("/login?error=true")
            }
        }

        session<UserSession>("auth-session") {
            validate { session -> if (session.name.isNotBlank()) session else null }
            challenge {
                call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "vous n avez pas de session valide"))
               // call.respondRedirect("/login?error=1")
            }
        }
    }
}
