package com.lib.session

import com.lib.model.Role
import kotlinx.serialization.Serializable

@Serializable
data class UserSession(val name: String, val count: Int = 1,val role: Role)
