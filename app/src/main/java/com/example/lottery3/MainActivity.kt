package com.example.lottery3
import android.content.res.Configuration
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lottery3.ui.theme.Lottery3Theme
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lottery3Theme {
                // A surface container using the 'background' color from the theme
                Background()
            }
        }
    }
}

@Composable
fun Background() {
    val config = LocalConfiguration.current
    val portraiteMode = remember { mutableStateOf(config.orientation) }
    if (portraiteMode.value == Configuration.ORIENTATION_PORTRAIT) {
        Surface(color = Color.Black) {
            Image(painter = painterResource(id = R.drawable.wallpaper), contentDescription = null, contentScale = ContentScale.FillHeight)
            Column(modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TitleDisplay(message = "Jason's Lottery", fontSize = 50f)
                Jason()
            }
        }
    } else {
        Surface(color = Color.Black) {
            Image(painter = painterResource(id = R.drawable.cloveraspectratio), contentDescription = null, contentScale = ContentScale.FillHeight)
            Column(modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                TitleDisplay(message = "Jason's Lottery", fontSize = 50f)
                Landscape()
            }
        }
    }
}

@Composable
fun TitleDisplay(message: String, fontSize: Float){
    Text(modifier = Modifier .padding(top = 5.dp),
        text = message,
        fontSize = fontSize.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Green
    )
}

@Composable
fun Jason (viewModel: LotteryViewModel = viewModel()) {
    val haptic = LocalHapticFeedback.current
    //Flashing Colors for Duplicate Wins
    LaunchedEffect(Unit) {
        launch {
            while (isActive) {
                delay(600L)
                viewModel.state = !viewModel.state
            }
        }
    }

    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .height(1200.dp),
        verticalArrangement = Arrangement.spacedBy(60.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(40.dp))
    {

        item {
            Text("Winning Numbers", color = Color.Yellow,
                fontSize = 35.sp, fontWeight = FontWeight.Bold)
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(200.dp)) {
                Text(viewModel.winButton1.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.winButton2.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(500.dp)
            ) {
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when (viewModel.winButton1Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.winButton1 = viewModel.winButtonFunction(1); viewModel.winButton1Color = true }) {
                    Image(painter = painterResource(id = R.drawable.hat),
                        contentDescription = null
                    )
                }
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when (viewModel.winButton2Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.winButton2 = viewModel.winButtonFunction(2); viewModel.winButton2Color = true }) {
                    Image(painter = painterResource(id = R.drawable.hat),
                        contentDescription = null
                    )
                }
            }
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(200.dp)) {
                Text(viewModel.winButton3.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.winButton4.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(500.dp)
            ) {
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when (viewModel.winButton3Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.winButton3 = viewModel.winButtonFunction(3); viewModel.winButton3Color = true  }) {
                    Image(
                        painter = painterResource(id = R.drawable.hat),
                        contentDescription = null
                    )
                }
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when ( viewModel.winButton4Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.winButton4 = viewModel.winButtonFunction(4); viewModel.winButton4Color = true  }) {
                    Image(painter = painterResource(id = R.drawable.hat),
                        contentDescription = null
                    )
                }
            }
        }

        item {
            Text("Your Numbers", color = Color.Yellow,
                fontSize = 35.sp, fontWeight = FontWeight.Bold)
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(270.dp)) {
                Text(viewModel.yourButton1.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton2.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton3.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(500.dp)
            ) {val context = LocalContext.current
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton1Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton1 = viewModel.yourButton(1); viewModel.yourButton1Wins =viewModel. winner(1, viewModel.yourButton1); viewModel.yourButton1Prize = viewModel.prizeSend(1);
                        if (viewModel.yourButton1 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton1Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton1Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color =  when (viewModel.yourButton2Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton2 = viewModel.yourButton(2); viewModel.yourButton2Wins =viewModel. winner(2, viewModel.yourButton2); viewModel.yourButton2Prize = viewModel.prizeSend(2);
                        if (viewModel.yourButton2 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton2Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton2Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton3Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton3 = viewModel.yourButton(3); viewModel.yourButton3Wins =viewModel. winner(3, viewModel.yourButton3); viewModel.yourButton3Prize = viewModel.prizeSend(3);
                        if (viewModel.yourButton3 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton3Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton3Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(270.dp)) {
                Text(viewModel.yourButton4.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton5.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton6.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {val context = LocalContext.current
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(500.dp)
            ) {

                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton4Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton4 = viewModel.yourButton(4); viewModel.yourButton4Wins =viewModel. winner(4, viewModel.yourButton4); viewModel.yourButton4Prize = viewModel.prizeSend(4);
                        if (viewModel.yourButton4 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton4Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton4Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color =  when (viewModel.yourButton5Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton5 = viewModel.yourButton(5); viewModel.yourButton5Wins =viewModel. winner(5, viewModel.yourButton5); viewModel.yourButton5Prize = viewModel.prizeSend(5);
                        if (viewModel.yourButton5 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton5Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton5Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton6Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton6 = viewModel.yourButton(6); viewModel.yourButton6Wins =viewModel. winner(6, viewModel.yourButton6); viewModel.yourButton6Prize = viewModel.prizeSend(6);
                        if (viewModel.yourButton6 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton6Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton6Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(270.dp)) {
                Text(viewModel.yourButton7.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton8.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton9.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(500.dp)
            ) {val context = LocalContext.current
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton7Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton7 = viewModel.yourButton(7); viewModel.yourButton7Wins =viewModel. winner(7, viewModel.yourButton7); viewModel.yourButton7Prize = viewModel.prizeSend(7);
                        if (viewModel.yourButton7 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton7Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton7Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton8Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton8 = viewModel.yourButton(8); viewModel.yourButton8Wins =viewModel. winner(8, viewModel.yourButton8); viewModel.yourButton8Prize = viewModel.prizeSend(8);
                        if (viewModel.yourButton8 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton8Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton8Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton9Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton9 = viewModel.yourButton(9); viewModel.yourButton9Wins =viewModel. winner(9, viewModel.yourButton9); viewModel.yourButton9Prize = viewModel.prizeSend(9);
                        if (viewModel.yourButton9 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton9Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton9Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(270.dp)) {
                Text(viewModel.yourButton10.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton11.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton12.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(500.dp)
            ) {val context = LocalContext.current
                Surface(
                    modifier = Modifier
                        .height(100.dp)
                        .width(100.dp)
                        .clip(CircleShape),
                    color = when (viewModel.yourButton10Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton10 = viewModel.yourButton(10); viewModel.yourButton10Wins =viewModel. winner(10, viewModel.yourButton10); viewModel.yourButton10Prize = viewModel.prizeSend(10);
                        if (viewModel.yourButton10 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton10Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton10Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton11Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton11 = viewModel.yourButton(11); viewModel.yourButton11Wins =viewModel. winner(11, viewModel.yourButton11); viewModel.yourButton11Prize = viewModel.prizeSend(11);
                        if (viewModel.yourButton11 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton11Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton11Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton12Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton12 = viewModel.yourButton(12); viewModel.yourButton12Wins =viewModel. winner(12, viewModel.yourButton12); viewModel.yourButton12Prize = viewModel.prizeSend(12);
                        if (viewModel.yourButton12 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton12Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton12Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(270.dp)) {
                Text(viewModel.yourButton13.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton14.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton15.toString(), color = Color.Yellow, fontSize = 35.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {val context = LocalContext.current
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(500.dp)
            ) {
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton13Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton13 = viewModel.yourButton(13); viewModel.yourButton13Wins =viewModel. winner(13, viewModel.yourButton13); viewModel.yourButton13Prize = viewModel.prizeSend(13);
                        if (viewModel.yourButton13 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton13Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton13Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton14Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton14 = viewModel.yourButton(14); viewModel.yourButton14Wins =viewModel. winner(14, viewModel.yourButton14); viewModel.yourButton14Prize = viewModel.prizeSend(14);
                        if (viewModel.yourButton14 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton14Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton14Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(100.dp)
                    .width(100.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton15Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton15 = viewModel.yourButton(15); viewModel.yourButton15Wins =viewModel. winner(15, viewModel.yourButton15); viewModel.yourButton15Prize = viewModel.prizeSend(15);
                        if (viewModel.yourButton15 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }}) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton15Prize, modifier = Modifier .padding(top = 20.dp),
                        fontWeight = FontWeight.Bold, fontSize = 30.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton15Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }

        item {
            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.win = viewModel.winNumbersArray();},
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Wining Numbers")
            }
        }

        item {
            TextField(value = viewModel.win,
                onValueChange = { viewModel.win },
                label = { Text("Winning Numbers") })
        }

        item {
            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.results = viewModel.yourNumbersArray(); },
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Your Numbers")
            }
        }

        item {
            TextField(value = viewModel.results,
                onValueChange = { viewModel.results },
                label = { Text("Your Numbers") })
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.numbersThatWon = viewModel.wonFunction() },
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Your Numbers Won")
            }
        }

        item {
            TextField(value = viewModel.numbersThatWon,
                onValueChange = { viewModel.numbersThatWon },
                label = { Text("Numbers You Won") })
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.duplicateWins =viewModel. winningNumbersDuplicates() },
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Duplicate Wins")
            }
        }

        item {
            TextField(value = viewModel.duplicateWins,
                onValueChange = { viewModel.duplicateWins },
                label = { Text("Duplicate Wins") })
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.prizesThatWon = viewModel.prizesWon() },
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Prizes")
            }
        }

        item {
            TextField(value = viewModel.prizesThatWon,
                onValueChange = { viewModel.prizesThatWon },
                label = { Text("Prizes You Won")})
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.moneyWon = viewModel.money() },
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue)
            ) {
                Text("Money")
            }
        }

        item {
            TextField(value = viewModel.moneyWon,
                onValueChange = { viewModel.moneyWon },
                label = { Text("Money You Won") })
        }

        item{
            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.clearGame(); viewModel.reset()},
                modifier = Modifier
                    .height(60.dp)
                    .width(200.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Clear Game")
            }
        }
    }
}

@Composable
fun Landscape (viewModel: LotteryViewModel = viewModel()) {
    val haptic = LocalHapticFeedback.current
    //Flashing Colors for Duplicate Wins
    LaunchedEffect(Unit) {
        launch {
            while (isActive) {
                delay(600L)
                viewModel.state = !viewModel.state
            }
        }
    }
    LazyColumn(modifier = Modifier
        .fillMaxSize()
        .verticalScroll(rememberScrollState())
        .height(800.dp),
        verticalArrangement = Arrangement.spacedBy(60.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        contentPadding = PaddingValues(40.dp))
    {

        item {
            Text("Winning Numbers", color = Color.Yellow,
                fontSize = 40.sp, fontWeight = FontWeight.Bold)
        }

        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(580.dp)) {
                Text(viewModel.winButton1.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.winButton2.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.winButton3.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.winButton4.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(1000.dp)
            ) {
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when (viewModel.winButton1Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.winButton1 = viewModel.winButtonFunction(1); viewModel.winButton1Color = true }) {
                    Image(painter = painterResource(id = R.drawable.hat),
                        contentDescription = null)
                }
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when (viewModel.winButton2Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress);  viewModel.winButton2 = viewModel.winButtonFunction(2); viewModel.winButton2Color = true }) {
                    Image(painter = painterResource(id = R.drawable.hat),
                        contentDescription = null)
                }
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when (viewModel.winButton3Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.winButton3 = viewModel.winButtonFunction(3); viewModel.winButton3Color = true  }) {
                    Image(painter = painterResource(id = R.drawable.hat),
                        contentDescription = null)
                }
                Surface(modifier = Modifier
                    .height(150.dp)
                    .width(150.dp),
                    color = when ( viewModel.winButton4Color) {
                        false -> Color.Yellow
                        else -> Color.Green },
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.winButton4 = viewModel.winButtonFunction(4); viewModel.winButton4Color = true  }) {
                    Image(painter = painterResource(id = R.drawable.hat),
                        contentDescription = null)
                }
            }
        }
        item {
            Text("Your Numbers", color = Color.Yellow,
                fontSize = 40.sp, fontWeight = FontWeight.Bold)
        }
        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(650.dp)) {
                Text(viewModel.yourButton1.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton2.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton3.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton4.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton5.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(1000.dp)
            ) {val context = LocalContext.current
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton1Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton1 = viewModel.yourButton(1); viewModel.yourButton1Wins =viewModel. winner(1, viewModel.yourButton1); viewModel.yourButton1Prize = viewModel.prizeSend(1);
                        if (viewModel.yourButton1 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton1Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton1Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color =  when (viewModel.yourButton2Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton2 = viewModel.yourButton(2); viewModel.yourButton2Wins =viewModel. winner(2, viewModel.yourButton2); viewModel.yourButton2Prize = viewModel.prizeSend(2);
                        if (viewModel.yourButton2 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton2Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton2Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton3Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton3 = viewModel.yourButton(3); viewModel.yourButton3Wins =viewModel. winner(3, viewModel.yourButton3); viewModel.yourButton3Prize = viewModel.prizeSend(3);
                        if (viewModel.yourButton3 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton3Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton3Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton4Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton4 = viewModel.yourButton(4); viewModel.yourButton4Wins =viewModel. winner(4, viewModel.yourButton4); viewModel.yourButton4Prize = viewModel.prizeSend(4);
                        if (viewModel.yourButton4 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton4Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton4Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color =  when (viewModel.yourButton5Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton5 = viewModel.yourButton(5); viewModel.yourButton5Wins =viewModel. winner(5, viewModel.yourButton5); viewModel.yourButton5Prize = viewModel.prizeSend(5);
                        if (viewModel.yourButton5 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton5Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton5Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }
        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(650.dp)) {
                Text(viewModel.yourButton6.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton7.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton8.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton9.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton10.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
            }
        }
        item {val context = LocalContext.current
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(1000.dp)
            ) {
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton6Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton6 = viewModel.yourButton(6); viewModel.yourButton6Wins =viewModel. winner(6, viewModel.yourButton6); viewModel.yourButton6Prize = viewModel.prizeSend(6);
                        if (viewModel.yourButton6 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton6Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton6Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton7Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton7 = viewModel.yourButton(7); viewModel.yourButton7Wins =viewModel. winner(7, viewModel.yourButton7); viewModel.yourButton7Prize = viewModel.prizeSend(7);
                        if (viewModel.yourButton7 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton7Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton7Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton8Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton8 = viewModel.yourButton(8); viewModel.yourButton8Wins =viewModel. winner(8, viewModel.yourButton8); viewModel.yourButton8Prize = viewModel.prizeSend(8);
                        if (viewModel.yourButton8 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton8Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton8Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton9Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton9 = viewModel.yourButton(9); viewModel.yourButton9Wins =viewModel. winner(9, viewModel.yourButton9); viewModel.yourButton9Prize = viewModel.prizeSend(9);
                        if (viewModel.yourButton9 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton9Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton9Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                        .height(120.dp)
                        .width(120.dp)
                        .clip(CircleShape),
                    color = when (viewModel.yourButton10Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton10 = viewModel.yourButton(10); viewModel.yourButton10Wins =viewModel. winner(10, viewModel.yourButton10); viewModel.yourButton10Prize = viewModel.prizeSend(10);
                        if (viewModel.yourButton10 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton10Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton10Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }
        item {
            Row( horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(650.dp)) {
                Text(viewModel.yourButton11.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton12.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton13.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton14.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
                Text(viewModel.yourButton15.toString(), color = Color.Yellow, fontSize = 50.sp, fontWeight = FontWeight.Bold)
            }
        }

        item {
            Row(horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.width(1000.dp)
            ) {val context = LocalContext.current
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton11Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton11 = viewModel.yourButton(11); viewModel.yourButton11Wins =viewModel. winner(11, viewModel.yourButton11); viewModel.yourButton11Prize = viewModel.prizeSend(11);
                        if (viewModel.yourButton11 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton11Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton11Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton12Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton12 = viewModel.yourButton(12); viewModel.yourButton12Wins =viewModel. winner(12, viewModel.yourButton12); viewModel.yourButton12Prize = viewModel.prizeSend(12);
                        if (viewModel.yourButton12 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton12Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton12Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton13Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton13 = viewModel.yourButton(13); viewModel.yourButton13Wins =viewModel. winner(13, viewModel.yourButton13); viewModel.yourButton13Prize = viewModel.prizeSend(13);
                        if (viewModel.yourButton13 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }  }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton13Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton13Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton14Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton14 = viewModel.yourButton(14); viewModel.yourButton14Wins =viewModel. winner(14, viewModel.yourButton14); viewModel.yourButton14Prize = viewModel.prizeSend(14);
                        if (viewModel.yourButton14 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() } }) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton14Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton14Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
                Surface(modifier = Modifier
                    .height(120.dp)
                    .width(120.dp)
                    .clip(CircleShape),
                    color = when (viewModel.yourButton15Wins) {
                        1 -> Color.Transparent
                        2 -> Color.Green
                        3 -> Color.Red
                        5 -> if (viewModel.state) Color.Green else Color.Magenta
                        else -> Color.Transparent},
                    onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.yourButton15 = viewModel.yourButton(15); viewModel.yourButton15Wins =viewModel. winner(15, viewModel.yourButton15); viewModel.yourButton15Prize = viewModel.prizeSend(15);
                        if (viewModel.yourButton15 == 0) {
                            Toast.makeText(context, "Click on all four of your WINNING NUMBERS before clicking on YOUR NUMBERS.",
                                Toast.LENGTH_LONG).show() }}) {
                    Image(painter = painterResource(id = R.drawable.coin),
                        contentDescription = null)
                    Text(viewModel.yourButton15Prize, modifier = Modifier .padding(top = 25.dp),
                        fontWeight = FontWeight.Bold, fontSize = 35.sp, textAlign = TextAlign.Center,
                        color = when (viewModel.yourButton15Wins){
                            2 -> Color.Blue
                            5 -> if (viewModel.state) Color.Blue else Color.Cyan
                            else -> Color.Red })
                }
            }
        }

        item {
            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.win = viewModel.winNumbersArray();},
                modifier = Modifier
                    .height(60.dp)
                    .width(400.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Wining Numbers")
            }
        }

        item {
            TextField(value = viewModel.win,
                onValueChange = { viewModel.win },
                label = { Text("Winning Numbers") })
        }

        item {
            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.results = viewModel.yourNumbersArray(); },
                modifier = Modifier
                    .height(60.dp)
                    .width(400.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Your Numbers")
            }
        }

        item {
            TextField(value = viewModel.results,
                onValueChange = { viewModel.results },
                label = { Text("Your Numbers") })
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.numbersThatWon = viewModel.wonFunction() },
                modifier = Modifier
                    .height(60.dp)
                    .width(400.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Your Numbers Won")
            }
        }

        item {
            TextField(value = viewModel.numbersThatWon,
                onValueChange = { viewModel.numbersThatWon },
                label = { Text("Numbers You Won") })
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.duplicateWins = viewModel. winningNumbersDuplicates() },
                modifier = Modifier
                    .height(60.dp)
                    .width(400.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Duplicate Wins")
            }
        }

        item {
            TextField(value = viewModel.duplicateWins,
                onValueChange = { viewModel.duplicateWins },
                label = { Text("Duplicate Wins") })
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.prizesThatWon = viewModel.prizesWon() },
                modifier = Modifier
                    .height(60.dp)
                    .width(400.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue
                )
            ) {
                Text("Prizes")
            }
        }

        item {
            TextField(value = viewModel.prizesThatWon,
                onValueChange = { viewModel.prizesThatWon },
                label = { Text("Prizes You Won")})
        }

        item {

            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.moneyWon = viewModel.money() },
                modifier = Modifier
                    .height(60.dp)
                    .width(400.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue)
            ) {
                Text("Money")
            }
        }

        item {
            TextField(value = viewModel.moneyWon,
                onValueChange = { viewModel.moneyWon },
                label = { Text("Money You Won") })
        }
        item{
            Button(onClick = { haptic.performHapticFeedback(HapticFeedbackType.LongPress); viewModel.clearGame(); viewModel.reset()},
                modifier = Modifier
                    .height(60.dp)
                    .width(400.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Yellow,
                    contentColor = Color.Blue)
            ) {
                Text("Clear Game")
            }
        }
    }
}



