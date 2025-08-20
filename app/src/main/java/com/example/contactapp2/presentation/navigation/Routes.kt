package com.example.contactapp2.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeScreen

@Serializable
data class AddEditScreen(var id: Int?)

@Serializable
data class EditContactScreen(var id: Int?)