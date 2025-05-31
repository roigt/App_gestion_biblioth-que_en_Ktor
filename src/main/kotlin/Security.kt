package com.lib


import com.lib.model.repository.FakeUserRepository
import com.lib.session.PasswordHandler
import com.lib.session.UserSession
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.auth.*
import io.ktor.server.response.*
import io.ktor.server.sessions.*
import io.ktor.server.plugins.cors.routing.*


fun Application.configureSecurity(userRepository: FakeUserRepository) {

    //gestion de session users
    install(Sessions) {
        cookie<UserSession>("user_session") {
            cookie.path = "/"
            cookie.maxAgeInSeconds = 900
            cookie.httpOnly = true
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
            }
        }

        session<UserSession>("auth-session") {
            validate { session -> if (session.name.isNotBlank()) session else null }
            challenge {
                call.respond(HttpStatusCode.Unauthorized, mapOf("error" to "vous n avez pas de session valide"))
            }
        }
    }
}
