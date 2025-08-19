package ru.maxly.qwx.Graphs.DataClasses

import kotlinx.serialization.Serializable

@Serializable
data class Bot(
    val name: String,
    val api: String
)