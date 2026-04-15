package com.example.myrecipeappviewmodel

import android.R.attr.top
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.myrecipeappviewmodel.ui.theme.MainViewModel
import java.time.format.TextStyle

//this recipe screen consists of all user interface so all of our composables
@Composable
fun RecipeScreen(modifier : Modifier= Modifier){
    //inside of our recipe screen we want to use our viewmodel because our viewmodel is going to allow us to get the data right
    val recipeViewModel: MainViewModel = viewModel()
    //recipeviewmodel object of type mainviewmodel and lets define this to just be a generic viewmodel for now
    val viewstate by recipeViewModel.categoriesState
    //we have our categorystate which allow us to get recipe state so that we know which recipe categories wehave loaded eg-
    //in our recipe screen the ui that i want to have inside of it is going to be a box
    Box(modifier = Modifier.fillMaxSize()){
        //what inside this box it depends - if we r loading i want to display the loading screen like loading icon so to speak the circular progress indicator
        //and when we r not loading i actually want to display the categories
        when{
            viewstate.loading -> {
                CircularProgressIndicator(modifier.align(androidx.compose.ui.Alignment.Center))
            }
            viewstate.error != null -> {
                Text("ERROR OCCURRED ")
            }
            else->{
                //display categories
                CategoryScreen(categories = viewstate.list)
                //categories state list we get from viewstate
            }
        }
    }
    }
//how each category item should look like- so one composable is going to take care of the category screen which needs to have categories to dispaly
//so this will be a list of categories
@Composable
fun CategoryScreen(categories: List<Category>){
    //so this category screen needs to have those category (created as in dataclass) in order to start displaying something so it doesnt care where it gets them, thats what our main ViewModel is taking care
    //go and display something called Lazy vertical grid - it allows to have items in a grid format
    //u can say how many columns u want to have and its lazy, so it allows u to scroll,which means it allows u to have a bunch of items in there.
    LazyVerticalGrid(GridCells.Fixed(2), modifier = Modifier.fillMaxSize()) {
        //means it wants fixed 2 grids cell
        //and it will have content - it will be our list of items
        //and the items we get from our viewstate,which contains diff categories
        //now inside of this lazy vertical grid - i get the lazy grid scope which gives me the individual items that i want to display so i can go ahead and say items which will be categories
        items(categories){
            category ->//for every single category item you have inside of list of categories..
            //pass that into new category item
            CategoryItem(category = category)
        }

    }
}
//now we need to say how each item look like - so will create another composable -
@Composable
fun CategoryItem(category: Category){
    //now we can go and use the category object that will be passed to each of the items to display
    //im going to display it inside of column
    Column(
        modifier = Modifier
            .padding(8.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // display a text - can have multiple parameters - each of this item has an image and text
        Image(//img needs painter so it needs to know what the img should look like-
            //so the content it should paint the image, so to speak
            //we can load that via using this remember -- and we get data from category.strCategoryThumb) - what should be the content
            //and this remember is going to asynchronously get us that image from internet
            painter = rememberAsyncImagePainter(category.strCategoryThumb),
            contentDescription = null,
            modifier = Modifier.fillMaxSize().aspectRatio(1f) //aspect ratio means that its just going to be as wide as it is high
        )

        Text(text = category.strCategory,//name of category
            color = Color.Black,
            style = androidx.compose.ui.text.TextStyle(fontWeight = FontWeight.Bold),
            modifier = Modifier . padding (top = 4.dp)
        )
    }
}
