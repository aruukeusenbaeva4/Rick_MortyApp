package com.example.rickmortyapp.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class Origin(
    val name: String,
    val url: String
)