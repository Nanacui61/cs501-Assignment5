package com.example.s5.q2
sealed class Hub(val route:String, val label:String){
  data object Notes:Hub("notes","Notes")
  data object Tasks:Hub("tasks","Tasks")
  data object Calendar:Hub("calendar","Calendar")
}
