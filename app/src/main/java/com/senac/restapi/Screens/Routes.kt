package com.senac.restapi.Screens

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object RouteMain: NavKey
@Serializable
data class RouteDetalhes(val id: Int): NavKey