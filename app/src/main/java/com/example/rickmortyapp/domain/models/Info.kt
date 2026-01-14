package com.example.rickmortyapp.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class Info(
    val count: Int,
    val next: String,
    val pages: Int,
    val prev: Any
)