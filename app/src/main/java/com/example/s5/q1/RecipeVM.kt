package com.example.s5.q1



import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

data class Recipe(val id:Long, val title:String, val ing:String, val steps:String)
data class RecipeUi(val list:List<Recipe> = listOf(
    Recipe(1,"Pasta","Pasta, Salt","Boil\nCook"),
    Recipe(2,"Salad","Lettuce, Tomato","Chop\nMix")
), val nextId:Long = 3)

class RecipeVM: ViewModel(){
    val ui = MutableStateFlow(RecipeUi())
    fun add(t:String,i:String,s:String):Long{
        val id = ui.value.nextId
        ui.update { it.copy(list = it.list + Recipe(id,t.trim(),i.trim(),s.trim()), nextId = id+1) }
        return id
    }
    fun get(id:Long) = ui.value.list.find { it.id==id }
}
