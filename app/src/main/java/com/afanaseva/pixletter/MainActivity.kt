package com.afanaseva.pixletter

import android.os.Bundle
import android.view.Surface
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.afanaseva.pixletter.ui.theme.PixLetterTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PixLetterTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }

                RoyalIn()
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun RoyalIn(){
    PixLetterTheme {
        GreetingText(massage = "Royal Decree! \nDear Daria\n His Majaesty the King\n Come to the castle befort sunset" , from = "От короля", modifier = Modifier.padding(8.dp))
    }
}
//fun Greeting(name: String, modifier: Modifier = Modifier) {
//    Surface(color = Color.Blue) {
//        Text(
//            text = "Hi my name $name",
//            modifier = modifier.padding(24.dp)
//        )
//    }
//}

@Composable
fun GreetingText(massage : String , from : String ,modifier: Modifier = Modifier){
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = modifier) {
        Text(
            text = massage,
            fontSize = 20.sp,
            lineHeight = 40.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = from,
            fontSize = 24.sp,
            modifier = Modifier
                .padding(16.dp)
                .align(alignment = Alignment.End)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PixLetterTheme {
        Greeting("Daria")
    }
}

@Composable
fun Greeting(x0: String) {
    TODO("Not yet implemented")
}