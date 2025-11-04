package com.example.s5.q3



sealed class BRoute(val route:String){
    data object Home: BRoute("home")
    data object Categories: BRoute("categories")
    data object List: BRoute("list"){              // list/{category}
        const val CAT = "category"
        val pattern = "$route/{$CAT}"
        fun of(cat:String) = "$route/$cat"
    }
    data object Detail: BRoute("detail"){          // detail/{category}/{id}
        const val CAT = "category"
        const val ID  = "id"
        val pattern = "$route/{$CAT}/{$ID}"
        fun of(cat:String, id:Int) = "$route/$cat/$id"
    }
}
