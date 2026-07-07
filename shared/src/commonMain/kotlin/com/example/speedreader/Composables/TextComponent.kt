package com.example.speedreader.Composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * The actual text displayed to the user with anchor point
 *
 * @param text: the text that will be displayed
 * @param anchorColor: the color of the anchor letter
 * @param textColor: The color of the non-anchor text
 */
@Composable
fun ReaderText(
    modifier: Modifier = Modifier,
    text: String,
    textColor: Color = Color.White,
    anchorColor: Color
){
    if (text == ""){
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(" ")
        }
    } else {
        val anchorCharIndex = if(text.length < 8) text.length/2 else 3
        val anchorChar = if(text.length < 8) text[(text.length/2)] else text[3]

        val minTextSize = 10.sp
        val maxTextSize = 30.sp

        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.Center
        ) {

            Text(
                modifier = Modifier.width(100.dp),
                text = text.slice(0..<anchorCharIndex),
                color = textColor,
                autoSize = TextAutoSize.StepBased(
                    minFontSize = minTextSize,
                    maxFontSize = maxTextSize
                ),
                textAlign = TextAlign.End
            )
            Text(
                text = anchorChar.toString(),
                color = anchorColor,
                autoSize = TextAutoSize.StepBased(
                    minFontSize = minTextSize,
                    maxFontSize = maxTextSize
                )
            )
            if (text.length > 1) {
                Text(
                    text = text.slice(anchorCharIndex + 1..text.lastIndex),
                    color = textColor,
                    autoSize = TextAutoSize.StepBased(
                        minFontSize = minTextSize,
                        maxFontSize = maxTextSize
                    )
                )
            }
        }
    }
}

@Preview
@Composable
fun ReaderTextPreview(){

    ReaderText(
        text = "Beans",
        anchorColor = Color.Red
    )
}