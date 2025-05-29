package com.lib.model

import kotlinx.serialization.Serializable

enum class Role {
    ADMIN,READER
}
@Serializable
data class Users(val username: String, val password: String,val role: Role)