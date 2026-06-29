package com.nutritrack.data.viewModels

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nutritrack.R
import com.nutritrack.data.AuthManager
import com.nutritrack.data.foodIntakes.FoodIntake
import com.nutritrack.data.foodIntakes.FoodIntakeRepository
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class QuestionnaireViewModel(context: Context) : ViewModel() {
    private val foodIntakeRepo = FoodIntakeRepository(context)
    private val activeUserID = AuthManager.getPatientID()!!.toInt()
    private var foodIntake: FoodIntake
    private var insert: Boolean
    private var personaValueDefault = "Select option"

    init {
        runBlocking {
            val fetchedFoodIntake = foodIntakeRepo.getFoodIntakeByID(activeUserID)
            foodIntake = fetchedFoodIntake ?: FoodIntake()
            insert = fetchedFoodIntake == null
        }
    }

    val categories =
        listOf(
            "Fruits",
            "Vegetables",
            "Grains",
            "Red Meat",
            "Seafood",
            "Poultry",
            "Fish",
            "Eggs",
            "Nuts/Seeds"
        )

    // Stores the personas as Triples containing the name, description and image id
    val personas = listOf(
        Triple(
            "Health Devotee",
            "I’m passionate about healthy eating & health plays a big part in my " +
                    "life. I use social media to follow active lifestyle personalities or get" +
                    " new recipes/exercise ideas. I may even buy superfoods or follow a " +
                    "particular type of diet. I like to think I am super healthy.",
            R.drawable.persona_1
        ),
        Triple(
            "Mindful Eater",
            "I’m health-conscious and being healthy and eating healthy is important to " +
                    "me. Although health means different things to different people, I make " +
                    "conscious lifestyle decisions about eating based on what I believe " +
                    "healthy means. I look for new recipes and healthy eating information on " +
                    "social media.",
            R.drawable.persona_2
        ),
        Triple(
            "Wellness Striver",
            "I aspire to be healthy (but struggle sometimes). Healthy eating is hard " +
                    "work! I’ve tried to improve my diet, but always find things that make it" +
                    " difficult to stick with the changes. Sometimes I notice recipe ideas or" +
                    " healthy eating hacks, and if it seems easy enough, I’ll give it a go.",
            R.drawable.persona_3
        ),
        Triple(
            "Balance Seeker",
            "I try and live a balanced lifestyle, and I think that all foods are okay " +
                    "in moderation. I shouldn’t have to feel guilty about eating a piece of " +
                    "cake now and again. I get all sorts of inspiration from social media " +
                    "like finding out about new restaurants, fun recipes and sometimes " +
                    "healthy eating tips.",
            R.drawable.persona_4
        ),
        Triple(
            "Health Procrastinator",
            "I’m contemplating healthy eating but it’s not a priority for me right " +
                    "now. I know the basics about what it means to be healthy, but it " +
                    "doesn’t seem relevant to me right now. I have taken a few steps to be " +
                    "healthier but I am not motivated to make it a high priority because " +
                    "I have too many other things going on in my life.",
            R.drawable.persona_5
        ),
        Triple(
            "Food Carefree",
            "I’m not bothered about healthy eating. I don’t really see the point and " +
                    "I don’t think about it. I don’t really notice healthy eating tips or " +
                    "recipes and I don’t care what I eat.",
            R.drawable.persona_6
        )
    )

    val questions =
        listOf(
            "What time of day approx. do you normally eat your biggest meal?",
            "What time of day approx. do you go to sleep at night?",
            "What time of day approx. do you wake up in the morning?"
        )

    val foods = listOf(
        foodIntake.fruits,
        foodIntake.vegetables,
        foodIntake.grains,
        foodIntake.redMeat,
        foodIntake.seafood,
        foodIntake.poultry,
        foodIntake.fish,
        foodIntake.eggs,
        foodIntake.nutsSeeds
    ).map { mutableStateOf(it) }

    val times = listOf(foodIntake.eatTime, foodIntake.sleepTime, foodIntake.wakeTime).map {
        mutableStateOf(it)
    }

    var persona by mutableIntStateOf(foodIntake.persona)
    var personaValue by mutableStateOf(if (foodIntake.persona >= 0) personas[foodIntake.persona].first else personaValueDefault)
    var viewIndex by mutableIntStateOf(-1)
    var showModal by mutableStateOf(false)
    var expanded by mutableStateOf(false)
    var personaError by mutableStateOf(false)
    var timesError by mutableStateOf(false)

    fun saveFoodIntake() {
        personaError = persona < 0
        timesError =
            times.any { it.value.isEmpty() } ||
                    times.map { it.value }.groupingBy { it }.eachCount().any { it.value > 1 }

        if (!personaError && !timesError) {
            val foodIntake = FoodIntake(
                foodIntakeID = activeUserID,
                fruits = foods[0].value,
                vegetables = foods[1].value,
                grains = foods[2].value,
                redMeat = foods[3].value,
                seafood = foods[4].value,
                poultry = foods[5].value,
                fish = foods[6].value,
                eggs = foods[7].value,
                nutsSeeds = foods[8].value,
                persona = persona,
                eatTime = times[0].value,
                sleepTime = times[1].value,
                wakeTime = times[2].value
            )

            viewModelScope.launch {
                if (insert) {
                    foodIntakeRepo.insert(foodIntake)
                } else {
                    foodIntakeRepo.update(foodIntake)
                }
            }
        }
    }


    class FoodIntakeViewModelFactory(context: Context) : ViewModelProvider.Factory {
        private val context = context.applicationContext
        override fun <T : ViewModel> create(modelClass: Class<T>) =
            QuestionnaireViewModel(context) as T
    }

}