
//Felipe de Jesus Gonzalez Molina
//22130802
package com.example.segundodia

import android.graphics.fonts.FontStyle
import android.os.Bundle
import android.os.Message
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.segundodia.ui.theme.SegundoDiaTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SegundoDiaTheme {
                Surface (
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0,0,0)
                ){
                        GreetingText(
                            message = "Felipe",
                            from = "22130802"
                        )
                    }
                }
            }
        }
    }

@Composable
fun Greeting(name: String, clase: String, modifier: Modifier = Modifier) {
    Column {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
        Text(
            text = "Felipe",
            fontSize = 38.sp
        )
        Text(
            text = "$clase",
            fontSize = 30.sp
        )
    }

    Column (
        content={
            Text(text = "Hola mundo")
            Text(text = "Expresion en content")
        }
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SegundoDiaTheme {
        Greeting("Android", clase = "Desarrollo Android")
    }
}

@Composable
fun GreetingText(message: String, from: String, modifier: Modifier = Modifier) {
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
        Text(
            text = message,
            fontSize = 110.sp,
            lineHeight = 110.sp,
            color = Color(255,0,110),
            fontWeight = FontWeight.Bold
        )
        Text(
            text = from,
            fontSize = 30.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(255,255,255)
        )
    }
}