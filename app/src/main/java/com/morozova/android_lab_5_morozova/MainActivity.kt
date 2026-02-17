package com.morozova.android_lab_5_morozova

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@Composable
fun MainScreen(){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFF))
    )
    TitleBlock()
    CombinedBoxes()
    ColorRow()
}

@Composable
fun TitleBlock(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(0.dp, 150.dp, 0.dp, 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row() {
            Text(
                text = "Compose-приложение"
            )
        }
        Row() {
            Text(
                text = "Row, Column, Size, ARGB"
            )
        }
    }
}

@Composable
fun ColorBox(color: Color){
    Column() {
        Box(
            modifier = Modifier
                .size(70.dp)
                .background(color)
                .padding(0.dp, 220.dp, 0.dp, 0.dp)
        )
    }
}

@Composable
fun CombinedBoxes(){
    Row(
        modifier = Modifier
            .padding(0.dp, 220.dp, 0.dp, 0.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Column(
            modifier = Modifier
                .padding(10.dp, 0.dp, 10.dp, 0.dp)
        ) { ColorBox(Color(0xFFFF0000)) }
        Column(
            modifier = Modifier
                .padding(10.dp, 0.dp, 10.dp, 0.dp)
        ) { ColorBox(Color(0xAAFF0000)) }
        Column(
            modifier = Modifier
                .padding(10.dp, 0.dp, 10.dp, 0.dp)
        ) { ColorBox(Color(0x80FFAF0000)) }
    }
}

@Composable
fun ColorRow(){
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .padding(top = 240.dp)
                .background(Color(0xFFD0D0D0))
                .size(330.dp, 50.dp)
                .align(Alignment.Center)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.padding(start = 5.dp)
                ) {
                    Text(
                        text = "Левая колонка",
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Текст 1",
                        fontSize = 14.sp
                    )
                }
                Column(
                    modifier = Modifier.padding(end = 5.dp)
                ) {
                    Text(
                        text = "Правая колонка",
                        fontSize = 14.sp
                    )
                    Text(
                        text = "Текст 2",
                        fontSize = 14.sp
                    )
                }

            }
        }
    }
}




//Scaffold(
//topBar = {
//    TopAppBar(
//        title = { Text(text = "Scafford example") }
//    )
//},
//floatingActionButton = {
//    FloatingActionButton({}) {
//        Text("+")
//    }
//}
//) {
//    paddingValues ->
//    Column(
//        modifier = Modifier
//            .fillMaxSize()
//            .padding(paddingValues),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        Text(text = "Основное содержимое экрана")
//    }
//}
//Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .background(Color.White)
//                    .padding(16.dp),
//                verticalArrangement = Arrangement.SpaceEvenly,
//                horizontalAlignment = Alignment.CenterHorizontally
//            ) {
//                Box(
//                    modifier = Modifier
//                        .size(100.dp)
//                        .background(Color((0xFFFF0000)))
//                )
//                Box(
//                    modifier = Modifier
//                        .size(100.dp)
//                        .background(Color(0x80FF0000))
//                )
//            }
//val symbols = "Hello World".filter { it.isLetter() }
//Column (modifier = Modifier
//.fillMaxSize()
//.padding(8.dp)
//.background(Color.Green),
//horizontalAlignment = Alignment.CenterHorizontally,
//verticalArrangement = Arrangement.SpaceEvenly){
//    Row(modifier = Modifier.fillMaxWidth(),
//        horizontalArrangement = Arrangement.SpaceEvenly) {
//        for (char in symbols) { Text (
//            text = char.toString(),
//            fontWeight = FontWeight.ExtraBold,
//            color = Color.Blue,
//            fontSize = 20.sp,
//            letterSpacing = 24.sp
//        ) }
//    }
//    Spacer(modifier = Modifier.heightIn(16.dp))
//    Row(modifier = Modifier.fillMaxWidth(),
//        horizontalArrangement = Arrangement.SpaceEvenly) {
//        for (char in symbols.reversed()) {  Text (
//            text = char.toString(),
//            fontWeight = FontWeight.ExtraBold,
//            color = Color.Red,
//            fontSize = 20.sp,
//            letterSpacing = 24.sp) }
//    }
//}
//            Column {
//                repeat(5) {
//                    Text(
//                        modifier = Modifier
//                            .background(Color.Green)
//                            .padding(top = 48.dp, start = 16.dp, end = 16.dp)
//                            .width(100.dp),
//                        text = "Hello World",
//                        fontWeight = FontWeight.ExtraBold,
//                        color = Color.Blue,
//                        fontSize = 20.sp,
//                        letterSpacing = 24.sp
//                    )
//                }
//            }
