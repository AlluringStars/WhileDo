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
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Вычисление суммы ряда")
        Text(text = "1 + 1/4 + 1/9 + 1/16 + ...")
        Spacer(modifier = Modifier.height(20.dp))

        // Поле ввода точности вычислений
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
            }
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
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Вычислить")
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "Результаты вычислений")

        Spacer(modifier = Modifier.height(8.dp))

        //$ = подставление значения переменной в строку (строковый шаблон)
        //%.6f = шаблон форматирования дрробного числа (6 знаков после запятой, f=дробное число)
        Text(
            text = "Сумма ряда: ${
                String.format(Locale.US, "%.6f", sum)
            }"
        )
        Text(
            text = "Последнее слагаемое: ${
                String.format(Locale.US, "%.10f", lastTerm)
            }"
        )
        Text(text = "Количество повторений: $count")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WhileDoTheme {
        Greeting("Android")
    }
}