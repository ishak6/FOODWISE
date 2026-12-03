package com.foodwise.app
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.foodwise.app.data.*
import kotlinx.coroutines.launch
class MainActivity:ComponentActivity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);val db=FoodwiseDatabase.get(applicationContext)
 setContent { MaterialTheme(colorScheme=lightColorScheme(primary=androidx.compose.ui.graphics.Color(0xFF176B4D),background=androidx.compose.ui.graphics.Color(0xFFF7F5EC))){
  val scope= rememberCoroutineScope();var foods by remember{mutableStateOf(emptyList<FoodEntity>())};var name by remember{mutableStateOf("")}
  LaunchedEffect(Unit){foods=db.foodDao().getAll()}
  Scaffold { p->LazyColumn(Modifier.fillMaxSize().padding(p).padding(20.dp),verticalArrangement=Arrangement.spacedBy(12.dp)){
   item { Text("FOODWISE",color=MaterialTheme.colorScheme.primary);Text("Eat well. Live wisely.",style=MaterialTheme.typography.headlineMedium);Text("Your personal food and nutrition workspace.") }
   item { OutlinedTextField(name,{name=it},label={Text("Food name")},modifier=Modifier.fillMaxWidth());Button(onClick={val v=name.trim();if(v.isNotEmpty())scope.launch{db.foodDao().upsert(FoodEntity(v.lowercase().replace(" ","-"),v,null,"UNKNOWN"));foods=db.foodDao().getAll();name=""}},modifier=Modifier.padding(top=8.dp)){Text("Add food")} }
   item { Text("My foods",style=MaterialTheme.typography.titleLarge) }
   if(foods.isEmpty()) item { Text("No foods saved yet.") }
   items(foods.size){i->ElevatedCard(Modifier.fillMaxWidth()){Column(Modifier.padding(16.dp)){Text(foods[i].name,style=MaterialTheme.typography.titleMedium);Text("State: ${foods[i].state}")}}}
  }}
 }}
 }
}