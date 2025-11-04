package com.example.s5.q1

sealed class Routes(val route:String, val label:String){
    data object Home:Routes("home","Home")
    data object Add:Routes("add","Add")
    data object Settings:Routes("settings","Settings")
    data object Detail:Routes("detail","Detail"){
        const val ARG = "id"
        val pattern = "$route/{$ARG}"        // detail/{id}
        fun of(id:Long) = "$route/$id"       // build route with id
    }
}
