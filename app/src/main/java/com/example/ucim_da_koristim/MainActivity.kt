package com.example.ucim_da_koristim

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import com.example.ucim_da_koristim.ui.theme.Ucim_da_koristimTheme
import ui.login
import ui.register

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            navGraph()
        }
    }
}


@Composable
fun navGraph()
{
    val navHostController = rememberNavController()

    NavHost(navController = navHostController, startDestination = "login"){
        composable(route = "login"){
            login( registerDugme = {
                navHostController.navigate("register")
            })
            Text("Ja pisem u Kotlin")

        }

        composable (route = "register" ){
            register()
            Text("Ja sam sad u register")
        }

    }
}

//@Composable
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Text(
//        text = "Hello $name!",
//        modifier = modifier
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun GreetingPreview() {
//    Ucim_da_koristimTheme {
//        Greeting("Android")
//    }
//}