package com.example.mynotes.screens

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mynotes.viewmodels.NotesViewModelFactory
import com.example.mynotes.repository.AuthRepository
import com.example.mynotes.repository.NotesRepository
import com.example.mynotes.roomdatabase.Note
import com.example.mynotes.roomdatabase.NoteDao
import com.example.mynotes.roomdatabase.NoteDatabase
import com.example.mynotes.ui.theme.MyNotesTheme
import com.example.mynotes.viewmodels.AuthViewModel
import com.example.mynotes.viewmodels.NotesViewModel

class MainActivity : ComponentActivity() {


// list of composable functions
    // 1. layouts
//    | Composable | Purpose |
//    |---|---|
//    | `Column` | Arrange items vertically |
//    | `Row` | Arrange items horizontally |
//    | `Box` | Stack items on top of each other |
//    | `LazyColumn` | Vertical scrolling list |
//    | `LazyRow` | Horizontal scrolling list |
//    | `BoxWithConstraints` | Layout based on available size |
//    | `Spacer` | Empty space |
    // 2. buttons
//    Button()
//    TextButton()
//    OutlinedButton()
//    ElevatedButton()
//    FilledTonalButton()
//    IconButton()
//    FloatingActionButton()

    //3. inputs
//    TextField()
//    OutlinedTextField()
//    BasicTextField()
//    Checkbox()
//    RadioButton()
//    Switch()
//    Slider()
//    RangeSlider()
    // 4. image and icons
//    Image()
//    Icon()

    //5. material ui
//    TopAppBar()
//    CenterAlignedTopAppBar()
//    MediumTopAppBar()
//    LargeTopAppBar()
//    NavigationBar()
//    NavigationRail()
//    NavigationDrawer()
//    ModalNavigationDrawer()

    //6. cards
//    Card()
//    ElevatedCard()
//    OutlinedCard()

    //7. dialogue
//    AlertDialog()
//    BasicAlertDialog()
//    Dialog()

    //8. menu
//    DropdownMenu()
//    DropdownMenuItem()

    //9. progress indicator
//    CircularProgressIndicator()
//    LinearProgressIndicator()

    //10. composition composables
//    LaunchedEffect()
//    DisposableEffect()
//    SideEffect()
//    remember()
//    rememberSaveable()
//    CompositionLocalProvider()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge( // this is important
            statusBarStyle = SystemBarStyle.auto(
                lightScrim = Color.TRANSPARENT,
                darkScrim = Color.TRANSPARENT
            ),
//            navigationBarStyle = SystemBarStyle.auto(
//                lightScrim = android.graphics.Color.TRANSPARENT,
//                darkScrim = android.graphics.Color.TRANSPARENT
//            )
        )
        val dao : NoteDao = NoteDatabase.getInstance(this).noteDao
        val repository = NotesRepository(dao)
        val authRepository = AuthRepository()

        // with viewmodel factory it will always store your viewmodel in viewmodel store
        // also we create viewmodel with constructor parameter android can not create viewmodel with constructor parameter
        // so we use viewmodel factory
        //also with viewmodel with parameter we use dependency injection
        // so to skip the viewmodel factory we need to use hilt this will create your viewmodel object

        // we can make factory by two ways

        //this first we use viewmodel factory provided by compose
        val factory = viewModelFactory {
            initializer { NotesViewModel(repository) }
        }
        //this is second we create our own factory class and pass repository
        val factory_auth = viewModelFactory {
            initializer { AuthViewModel(authRepository) }
        }

        // this is second we create our own factory class and pass repository
        val factory_by_class = NotesViewModelFactory(repository)

        // we allways create factory in oncreate above set content and create viewmodel in set content as shown
        //bellow


        setContent {
            MyNotesTheme {
                val viewModel: NotesViewModel = viewModel(factory = factory)
                val authViewModel: AuthViewModel = viewModel(factory = factory_auth)
                //if we want to pass param created by class we use below
                //val viewModel: NotesViewModel = viewModel(factory = factory_by_class)
                // this is how you pass view model to compose functions
                NotesAppNavigation(viewModel,authViewModel)
            }
        }
    }
}

@Composable
fun HomeScreen(navController1: NavHostController, viewModel: NotesViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            modifier = Modifier
                .padding(16.dp),
            text = "My Notes",
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Box(modifier = Modifier.fillMaxSize()) {
            ListComposable(navController1,viewModel,
                {noteId ->navController1.navigate("edit/$noteId")},
                onDeleteClick = {note->viewModel.deleteNote(note)}
            )
            FloatingActionButton(
                onClick = {
                    navController1.navigate("add")
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(16.dp).clip(CircleShape)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")

            }
        }
    }
}


var merimarzi = { a:Int, b:Int -> a+b }
var merimarzi2 :(Int,Int) ->Int = {a,b -> a+b} // with return type we can write like this



@Composable
fun NotesAppNavigation(viewModel: NotesViewModel, authViewModel: AuthViewModel) {
//navigation is for navigating between screens in jetpack compose it has two components
    //
    val navController = rememberNavController() //1) first is nave controller which is responsible for navigation


    Scaffold() { innerPadding ->
        NavHost(navController = navController, //2) second is nave host which include all composable functions
            startDestination = "home", //3) third is start destination which is home
            // your app will show this screen as soon as it launches
            modifier = Modifier.padding(innerPadding)) {

            composable("home") { // each composable screen has its name so that it will know where to navigate
                HomeScreen(navController,viewModel)
            }

            composable ("add"){
                AddNoteScreen(navController, viewModel)
            }

            composable("edit/{noteId}",
                arguments = listOf(navArgument("noteId") { type = NavType.IntType })
            )

            { backStackEntry ->

                val noteId = backStackEntry.arguments?.getInt("noteId")?:-1
                EditNoteScreen(navController, viewModel, noteId)
            }


        }

    }
}









