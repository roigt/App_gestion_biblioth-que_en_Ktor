package com.lib.session

import org.mindrot.jbcrypt.BCrypt
object PasswordHandler {

    /**
     * Hache un mot de passe en clair en utilisant bcrypt.
     *
     * @param password Le mot de passe en clair à hacher.
     * Le sel (salt) est généré automatiquement par BCrypt.gensalt()
     * @return Le mot de passe haché.
     */
    fun hashPassword(password: String): String {
        return BCrypt.hashpw(password, BCrypt.gensalt(12))
    }

    /**
     * Vérifie un mot de passe en clair par rapport à un mot de passe haché stocké.
     *
     * @param plainPassword Le mot de passe en clair fourni par l'utilisateur.
     * @param hashedPassword Le mot de passe haché stocké (provenant de la base de données, par exemple).
     * @return True si le mot de passe en clair correspond au mot de passe haché, false sinon.
     */
    fun verifyPassword(plainPassword: String, hashedPassword: String): Boolean {
        return BCrypt.checkpw(plainPassword, hashedPassword)
    }
}