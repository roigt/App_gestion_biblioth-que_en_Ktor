package com.lib

import com.lib.model.repository.FakeBookRepository
import com.lib.model.repository.FakeUserRepository
import com.lib.model.services.BookRepository
import io.ktor.server.application.*
import java.sql.Connection

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {

    val dbConnection: Connection = connectToPostgres(embedded = false); //true on utilise une db h2 embarquée ou false si on veut utiliser postgres
    val bookRepository:BookRepository= FakeBookRepository(dbConnection);
    val userRepository = FakeUserRepository();

    configureSerialization();
    configureSecurity(userRepository)
    configureRouting(userRepository,bookRepository)

}

