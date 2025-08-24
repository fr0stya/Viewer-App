package com.example.myapplication.ui.screens

import kotlinx.serialization.Serializable

sealed interface Screens {

    @Serializable
    data object MainScreen : Screens

    @Serializable
    data class DetailScreen(val id: Int) : Screens

}