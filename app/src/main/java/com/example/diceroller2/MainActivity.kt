package com.example.diceroller2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    TwoPlayerDiceGame()
                }
            }
        }
    }
}

@Composable
fun TwoPlayerDiceGame() {

    // GAME STATE
    var player1Score by remember { mutableStateOf(0) }
    var player2Score by remember { mutableStateOf(0) }
    var activePlayer by remember { mutableStateOf(1) }
    var isGameOver by remember { mutableStateOf(false) }
    var diceValue by remember { mutableStateOf(1) }

    val diceImage = when (diceValue) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // SCORE DISPLAY
            Row(
                modifier = Modifier.padding(bottom = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Player 1: $player1Score", fontSize = 16.sp)
                Spacer(modifier = Modifier.width(24.dp))
                Text("Player 2: $player2Score", fontSize = 16.sp)
            }

            // GAME OVER CARD
            if (isGameOver) {
                Card(
                    modifier = Modifier.padding(16.dp),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("GAME OVER", fontSize = 18.sp)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (player1Score >= 20) "Player 1 wins!"
                            else "Player 2 wins!"
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                player1Score = 0
                                player2Score = 0
                                diceValue = 1
                                activePlayer = 1
                                isGameOver = false
                            }
                        ) {
                            Text("Play Again")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // DICE IMAGE
            Image(
                painter = painterResource(diceImage),
                contentDescription = "Dice showing $diceValue",
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // BUTTONS
            Row {
                Button(
                    onClick = {
                        val roll = (1..6).random()
                        diceValue = roll
                        if (activePlayer == 1) {
                            player1Score += roll
                        } else {
                            player2Score += roll
                        }

                        if (player1Score >= 20 || player2Score >= 20) {
                            isGameOver = true
                        }
                    },
                    enabled = !isGameOver
                ) {
                    Text("Roll Dice")
                }

                Spacer(modifier = Modifier.width(12.dp))

                Button(
                    onClick = {
                        activePlayer = if (activePlayer == 1) 2 else 1
                    },
                    enabled = !isGameOver
                ) {
                    Text("Pass Turn")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TwoPlayerDicePreview() {
    MaterialTheme {
        TwoPlayerDiceGame()
    }
}