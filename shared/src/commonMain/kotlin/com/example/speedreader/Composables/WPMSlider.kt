package com.example.speedreader.Composables

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowLeft
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import speedreader.shared.generated.resources.Res
import speedreader.shared.generated.resources.wordsPerMinuteShorthand
import kotlin.math.roundToInt

@Composable
fun WPMSlider(
    modifier: Modifier = Modifier,
    wpm: Float,
    onWPMChange: (Float) -> Unit
){
    var showSlider by rememberSaveable { mutableStateOf(true) }
    var textState by rememberSaveable { mutableStateOf("") }
    val numberRegex = Regex("^\\d{0,4}\$")

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconButton(
            onClick =  {showSlider = !showSlider}
        ){
            Icon(
                imageVector = Icons.AutoMirrored.Default.ArrowLeft,
                contentDescription = null,
            )
        }
        if(showSlider){
            Slider(
                modifier = Modifier
                    .padding(10.dp)
                    .weight(4f),
                value = wpm,
                onValueChange = onWPMChange,
                valueRange = 0f..1000f,
            )
        } else {
            OutlinedTextField(
                modifier = modifier
                    .padding(start = 10.dp, end = 10.dp, bottom = 10.dp)
                    .weight(4f),
                value = textState,
                onValueChange = {newText ->
                    if(newText.matches(numberRegex)){
                        textState = newText
                        if(newText != "" && newText.toInt() <= 1000) onWPMChange(newText.toFloat())
                    }
                },
                label = {Text(stringResource(Res.string.wordsPerMinuteShorthand))}
            )
        }
        Text(
            modifier = Modifier
                .padding(top = 10.dp, bottom = 10.dp, end = 10.dp),
            text = "${stringResource(Res.string.wordsPerMinuteShorthand)}: ${wpm.roundToInt()}"
        )
    }
}

@Preview
@Composable
fun WPMSliderPreview(){
    var wpm by remember { mutableFloatStateOf(0f) }

    WPMSlider(
        wpm = wpm,
        onWPMChange = {value -> wpm = value}
    )
}