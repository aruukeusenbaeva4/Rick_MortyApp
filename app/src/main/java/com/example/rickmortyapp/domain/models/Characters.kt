package com.example.rickmortyapp.domain.models


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class Characters(
    val info: Info,
    val results: List<Result>
)