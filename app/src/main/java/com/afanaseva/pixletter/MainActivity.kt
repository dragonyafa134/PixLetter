package com.afanaseva.pixletter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.afanaseva.pixletter.ui.theme.PixLetterTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource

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

//                RoyalIn()
                GreetingImage(
                    massage = stringResource(R.string.king_mess),
                    from = "От короля", modifier = Modifier.padding(8.dp))
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun RoyalIn(){
    PixLetterTheme {
//        GreetingText
        GreetingImage(
            massage = stringResource(R.string.king_mess),
            from = "От короля", modifier = Modifier.padding(8.dp))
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
        modifier = modifier
            .border(
                width = 2.dp,
                color = Color.White,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(16.dp))
    {
        Inv()
        Text(
            text = massage,
            fontSize = 20.sp,
            lineHeight = 40.sp,
            textAlign = TextAlign.Center,
            color = Color.White
        )
        Text(
            text = from,
            fontSize = 24.sp,
            color = Color.White,
            modifier = Modifier
                .padding(16.dp)
                .align(alignment = Alignment.End)
        )
    }
}

//2 часть
@Composable
fun GreetingImage(massage: String, from : String, modifier: Modifier = Modifier){
    val image = painterResource(R.drawable.photo_2025_11_19_12_57_18)
    Box(modifier) {
        Image(
            painter = image,
            contentDescription = null,
            contentScale = ContentScale.FillHeight,
            alpha = 0.9F,
            modifier = Modifier.fillMaxSize(),
        )
        GreetingText(
            massage = massage,
            from = from,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp)
        )
    }
}

@Composable
fun Inv(modifier: Modifier = Modifier){
    Text(
        text = stringResource(R.string.inv),
        fontSize = 28.sp,
        color = Color.Yellow,
        textAlign = TextAlign.Center,
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    )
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