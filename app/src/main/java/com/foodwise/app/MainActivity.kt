package com.foodwise.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.foodwise.app.data.RoomFoodRepository
import com.foodwise.app.domain.AddFoodUseCase
import com.foodwise.app.domain.DeleteFoodUseCase
import com.foodwise.app.domain.FoodRecord
import com.foodwise.app.domain.FoodRepository
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository: FoodRepository = RoomFoodRepository(applicationContext)

        setContent {
            val addFood = remember(repository) { AddFoodUseCase(repository) }
            val deleteFood = remember(repository) { DeleteFoodUseCase(repository) }
            val scope = rememberCoroutineScope()

            var foods by remember { mutableStateOf(emptyList<FoodRecord>()) }
            var name by remember { mutableStateOf("") }
            var error by remember { mutableStateOf("") }

            LaunchedEffect(repository) {
                runCatching { repository.listFoods() }
                    .onSuccess { foods = it }
                    .onFailure { error = it.message ?: "Could not load foods" }
            }

            val onAddFood: () -> Unit = {
                scope.launch {
                    runCatching { addFood(name) }
                        .onSuccess {
                            foods = repository.listFoods()
                            name = ""
                            error = ""
                        }
                        .onFailure { error = it.message ?: "Could not save food" }
                }
            }

            val onRemoveFood: (String) -> Unit = { foodId ->
                scope.launch {
                    runCatching { deleteFood(foodId) }
                        .onSuccess {
                            foods = repository.listFoods()
                            error = ""
                        }
                        .onFailure { error = it.message ?: "Could not remove food" }
                }
            }

            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF176B4D),
                    background = Color(0xFFF7F5EC)
                )
            ) {
                FoodListScreen(
                    foods = foods,
                    name = name,
                    error = error,
                    onNameChange = { name = it },
                    onAddFood = onAddFood,
                    onRemoveFood = onRemoveFood
                )
            }
        }
    }
}

@Suppress("ktlint:standard:function-naming")
@Composable
private fun FoodListScreen(
    foods: List<FoodRecord>,
    name: String,
    error: String,
    onNameChange: (String) -> Unit,
    onAddFood: () -> Unit,
    onRemoveFood: (String) -> Unit
) {
    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "FOODWISE",
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Eat well. Live wisely.",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(text = "Your personal food and nutrition workspace.")
            }

            item {
                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,
                    label = { Text("Food name") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Button(
                    onClick = onAddFood,
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Text("Add food")
                }
                if (error.isNotBlank()) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }

            item {
                Text(
                    text = "My foods",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            if (foods.isEmpty()) {
                item { Text("No foods saved yet.") }
            }

            items(
                items = foods,
                key = { food -> food.id }
            ) { food ->
                ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = food.name,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(text = "State: ${food.state.name.lowercase()}")
                        }
                        TextButton(onClick = { onRemoveFood(food.id) }) {
                            Text("Remove")
                        }
                    }
                }
            }
        }
    }
}
