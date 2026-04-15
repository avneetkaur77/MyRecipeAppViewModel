package com.example.myrecipeappviewmodel.ui.theme

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.Lifecycle
import androidx.compose.runtime.State
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipeappviewmodel.Category
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _categorieState = mutableStateOf(RecipeState())
    val categoriesState: State<RecipeState> = _categorieState//this public variable will be exposed to other classes that want to access them
     init{
        fetchCategories()
    }

    private fun fetchCategories(){
        //we r going to use view model scope - provides a launch for suspend functions to be processed
        //a suspend function is something that runs in the background
        // and if u want to start a suspend function you have to start it inside of a coroutine - so for that to happen we can use viewmodelscope
        viewModelScope.launch{
            //coroutine space is this - coroutine is basically allowing you to run a routine in the background and code in the background
            try{
                //try - catch as whenever downloading data from internet - things can go wrong
                val response = recipeService.getCategories()//getting response from service
                _categorieState.value = _categorieState.value.copy(
                    list = response.categories,
                    loading = false,
                    error = null
                )

            }
            catch(e: Exception){
                _categorieState.value = _categorieState.value.copy(
                    loading = false,
                    error = "error fetching categories ${e.message}"

                )
            }
        }

    }

    data class RecipeState(
        val loading:Boolean=true,
        val list: List<Category> = emptyList(),
        val error: String?= null //that means nullable string
        //whenever u want a variable to be able to become null you use ?= nullable

    )
}