package com.example.whiledo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.whiledo.ui.theme.WhileDoTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import java.util.Locale

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.whiledo.ui.theme.LavenderBackground
import com.example.whiledo.ui.theme.Lavender
import com.example.whiledo.ui.theme.LightPurple
import com.example.whiledo.ui.theme.BrightPurple
import com.example.whiledo.ui.theme.BrightPink
import com.example.whiledo.ui.theme.LightPink
import com.example.whiledo.ui.theme.DarkPurple

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WhileDoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    var epsilon by remember { mutableStateOf("") }
    var sum by remember { mutableStateOf(0.0) } //сумма ряда
    var lastTerm by remember { mutableStateOf(0.0) } //последнее слагаемое
    var count by remember { mutableStateOf(0) } //кол-во повторений цикла
    var errorMessage by remember { mutableStateOf("") } //для ошибки
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(LavenderBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Вычисление суммы ряда",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = DarkPurple
        )
        Spacer(modifier = Modifier.height(24.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Lavender
            )
        ) {
            Text(
                text = "S = 1 + 1/4 + 1/9 + 1/16 + ...",
                modifier = Modifier.padding(16.dp),
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = DarkPurple
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        // Поле ввода вычислений
        OutlinedTextField(
            value = epsilon,
            onValueChange = {
                epsilon = it
                errorMessage = ""
            },
            label = { Text("Введите ε") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            isError = errorMessage.isNotEmpty(),
            supportingText = {
                if (errorMessage.isNotEmpty()) {
                    Text(text = errorMessage)
                }
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = BrightPurple,
                unfocusedBorderColor = LightPurple,
                focusedLabelColor = BrightPurple,
                unfocusedLabelColor = DarkPurple,
                focusedTextColor = DarkPurple,
                unfocusedTextColor = DarkPurple,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                cursorColor = BrightPurple
            )
        )

        //Кнопка вычисления и алгоритм
        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val eps = epsilon.replace(',', '.').toDoubleOrNull()

                // Обнуляем предыдущие результаты
                sum = 0.0
                lastTerm = 0.0
                count = 0

                // Проверяем введённые данные
                if (epsilon.isBlank()) {
                    errorMessage = "Введите значение ε"
                } else if (eps == null || !eps.isFinite()) {
                    errorMessage = "Введите корректное число"
                } else if (eps <= 0) {
                    errorMessage = "Число должно быть больше нуля"
                } else if (eps < 0.00000001) {
                    errorMessage = "Введённое число слишком маленькое"
                } else {
                    errorMessage = ""

                    var n = 1 //номер 1го слагаемого
                    var term = 1.0 / (n.toDouble() * n) //вычисляем 1ое слагаемое (текущее)

                    //!!!!!!!!Цикл
                    while (term >= eps) {
                        sum = sum + term
                        count++

                        n++
                        term = 1.0 / (n.toDouble() * n)
                    }

                    lastTerm = term //сохраняем слагаемое, остановившее цикл
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(26.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = BrightPurple,
                contentColor = Color.White
            )
        ) {
            Text(
                text = "Вычислить",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        //$ = подставление значения переменной в строку (строковый шаблон)
        //%.6f = шаблон форматирования дрробного числа (6 знаков после запятой, f=дробное число)

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = LightPink
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    text = "Результаты вычислений",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrightPurple
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = "Сумма ряда",
                    fontSize = 14.sp,
                    color = DarkPurple
                )
                Text(
                    text = String.format(Locale.US, "%.6f", sum),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = BrightPurple
                )
                Spacer(modifier = Modifier.height(12.dp))
                HorizontalDivider(
                    thickness = 1.dp,
                    color = BrightPink
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Последнее слагаемое",
                    fontSize = 14.sp,
                    color = DarkPurple
                )
                Text(
                    text = String.format(Locale.US, "%.10f", lastTerm),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = DarkPurple
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Количество повторений",
                    fontSize = 14.sp,
                    color = DarkPurple
                )
                Text(
                    text = "$count",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    color = DarkPurple
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WhileDoTheme {
        Greeting("Android")
    }
}