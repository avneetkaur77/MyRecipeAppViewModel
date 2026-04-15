package com.example.myrecipeappviewmodel
//what does our dataclass tend to contain - what are the details
//that we are going to get from our mealDB in terms of categories
//from mealdb i got categories link and on going i found what category is there and passed them
data class Category(val idCategory: String,
    val strCategory: String,
    val strCategoryThumb:String,
    val strCategoryDescription: String
)
//so now our data class has same property that we need to get from mealDB
//we get list of property item category as per our json throug DB
data class CategoriesResponse(val categories:List<Category>)
