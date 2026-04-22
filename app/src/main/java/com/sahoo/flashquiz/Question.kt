package com.sahoo.flashquiz

import java.io.Serializable

data class Question(
    val question: String,
    val answer: String,
    val options: List<String>,
    val correctOptionIndex: Int
) : Serializable
