package com.example.moviles

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun MyTextView(){
    val myFontColor = Color.Magenta
    val tamanioFuente = 40.sp

    Text(text = stringResource(R.string.hello_world),
        color = myFontColor,
        fontSize = tamanioFuente,
        fontStyle = FontStyle.Italic,
        fontWeight = FontWeight.Thin,
        fontFamily = FontFamily.Cursive,
        letterSpacing = 10.sp, //espacio entre letra
        lineHeight = 77.sp, // espacio entre renglones
        textDecoration = TextDecoration.Underline,
        textAlign = TextAlign.Justify,
        maxLines = 5,
        minLines = 4, // no puede ser mayor a maxLines
        overflow = TextOverflow.Ellipsis
    )
}

