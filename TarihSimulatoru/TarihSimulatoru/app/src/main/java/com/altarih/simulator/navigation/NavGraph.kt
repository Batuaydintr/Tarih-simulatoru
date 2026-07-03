package com.altarih.simulator.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Survey : Screen("survey")
    object Result : Screen("result")
}
