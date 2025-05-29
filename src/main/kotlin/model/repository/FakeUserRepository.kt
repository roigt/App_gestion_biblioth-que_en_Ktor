package com.lib.model.repository


import com.lib.model.Role
import com.lib.model.Users
import com.lib.session.PasswordHandler

class FakeUserRepository {
    private val users = mutableListOf(
        Users("admin", PasswordHandler.hashPassword("admin123"),Role.ADMIN),
        Users("user",  PasswordHandler.hashPassword("user123"), Role.READER)
    )

    fun addUser(user: Users): Boolean {
        if (users.any { it.username == user.username }) {
            return false
        }
        users.add(user)
        return true
    }

    fun findUserByUsername(username: String): Users? {
        return users.find { it.username == username }
    }

    fun validateCredentials(username: String, password: String): Boolean {
        return users.any { it.username == username && it.password == password }
    }

    fun allUsers(): List<Users> = users.toList()
}