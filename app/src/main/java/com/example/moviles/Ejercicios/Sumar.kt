package com.example.moviles.Ejercicios

import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.tooling.preview.Preview

@Preview(showBackground = true)
@Composable
fun MatematicasView() {

    // --- ESTADOS (Variables que guardan los datos) ---
    // 'remember' permite que el valor se mantenga aunque la pantalla se redibuje.
    // 'mutableStateOf' hace que la UI se actualice automáticamente cuando cambia el texto.
    var numero1 by remember { mutableStateOf("") }
    var numero2 by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    // --- FUNCIONES DE LÓGICA ---

    // Función que realiza la operación de suma
    fun sumar() {
        // Verifica que ambos campos se puedan convertir a números enteros (que no sean nulos)
        if (numero2.toIntOrNull() != null && numero1.toIntOrNull() != null) {
            val suma = numero1.toInt() + numero2.toInt()
            resultado = suma.toString()
        }
        // Validaciones de error por si algún campo está vacío o mal escrito
        else if (numero2.toIntOrNull() == null) {
            resultado = "el segundo número no es válido. Favor ingresar un número"
        }
        else if (numero1.toIntOrNull() == null) {
            resultado = "el primer número no es válido"
        }
    }

    // Función para validar la entrada de texto (evita que se escriban letras)
    fun validarNumero(texto: String, datoPrevio: String): String {
        // Si el texto nuevo es un número válido o está vacío, lo acepta
        return if (texto.toIntOrNull() != null || texto == "") {
            texto
        } else {
            // Si el usuario escribe algo que no es número, devuelve el valor anterior
            datoPrevio
        }
    }

    // --- DISEÑO DE LA INTERFAZ (UI) ---

    // Column organiza los elementos uno debajo del otro
    Column(
        modifier = Modifier.fillMaxSize(), // Ocupa toda la pantalla
        horizontalAlignment = Alignment.CenterHorizontally, // Centra horizontalmente
        verticalArrangement = Arrangement.Center // Centra verticalmente
    ) {

        // Primer campo de texto
        Text(text = "Ingresa un número:", fontSize = 32.sp)
        TextField(
            value = numero1,
            onValueChange = { textoIngresado ->
                // Actualiza numero1 solo si pasa la validación
                numero1 = validarNumero(textoIngresado, numero1)
            }
        )

        // Segundo campo de texto
        Text(text = "Ingresa otro número:", fontSize = 32.sp)
        TextField(
            value = numero2,
            onValueChange = { textoIngresado ->
                // Actualiza numero2 solo si pasa la validación
                numero2 = validarNumero(textoIngresado, numero2)
            }
        )

        // Espaciador para separar los campos del botón
        Spacer(modifier = Modifier.height(24.dp))

        // Botón para ejecutar la función sumar
        Button(onClick = {
            sumar()
        }) {
            Text(text = "Sumar")
        }

        // Muestra el resultado de la operación o el mensaje de error
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = resultado, fontSize = 20.sp, color = Color.Blue)
    }
}