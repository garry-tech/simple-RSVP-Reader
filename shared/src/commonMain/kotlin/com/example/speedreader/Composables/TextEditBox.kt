package com.example.speedreader.Composables

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.stringResource
import speedreader.shared.generated.resources.Res
import speedreader.shared.generated.resources.textEditBoxLabel

@Composable
fun TextEditBox(
    modifier: Modifier = Modifier,
    text: String,
    onTextFieldValueChange: (String) -> Unit,
){
    OutlinedTextField(
        modifier = modifier,
        value = text,
        onValueChange = onTextFieldValueChange,
        label = {Text(stringResource(Res.string.textEditBoxLabel))},
        minLines = 10
    )
}

@Preview
@Composable
fun TextEditBoxPreview(){
    var text by rememberSaveable { mutableStateOf("") }
    TextEditBox(
        text = text,
        onTextFieldValueChange = {text = it},
    )
}