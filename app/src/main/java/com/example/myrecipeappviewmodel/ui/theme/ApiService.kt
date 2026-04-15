package com.example.myrecipeappviewmodel.ui.theme

import com.example.myrecipeappviewmodel.CategoriesResponse
import retrofit2.Retrofit
import retrofit2.http.GET
import retrofit2.converter.gson.GsonConverterFactory
private val retrofit= Retrofit.Builder().baseUrl("https://www.themealdb.com/api/json/v1/1/")
//now we need to add something to it using.
//Then we need to build our retrofit URL, so to speak, and I'm using the base URL and the base URL.
.addConverterFactory(GsonConverterFactory.create())
.build()

val recipeService = retrofit.create(ApiService::class.java)

interface ApiService{
    @GET("categories.php")
    suspend fun getCategories(): CategoriesResponse
}


