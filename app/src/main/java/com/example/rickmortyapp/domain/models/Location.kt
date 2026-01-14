package com.example.rickmortyapp.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class Location(
    val name: String,
    val url: String
)