package com.lib.model

import com.lib.utils.LocalDateTimeSerializer
import kotlinx.serialization.Serializable
import java.time.LocalDateTime


@Serializable
data class Book(
    val title: String,
    val description: String,
    val author: String,
    val publisher: String,
    val publicationYear: Int,
    val language: String,
    val pages: Int,
    val genre: String,
    val format: String,
    val available: Boolean,
    @Serializable(with = LocalDateTimeSerializer::class)
    val createdAt: LocalDateTime

)
