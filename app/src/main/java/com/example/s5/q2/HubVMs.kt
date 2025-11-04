package com.example.s5.q2


import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class NotesVM: ViewModel(){
    val text = MutableStateFlow("")
}
data class Task(val label:String, val done:Boolean=false)
class TasksVM: ViewModel(){
    val list = MutableStateFlow(listOf(Task("Buy milk"), Task("Email TA")))
    fun toggle(i:Int){ list.update { it.toMutableList().also { m -> m[i] = m[i].copy(done=!m[i].done) } } }
}
