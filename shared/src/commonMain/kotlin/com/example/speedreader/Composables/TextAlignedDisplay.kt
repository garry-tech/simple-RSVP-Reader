package com.example.speedreader.Composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun TextAlignedDisplay(
    modifier: Modifier = Modifier,
    text: String,
    anchorColor: Color,
    backgroundColor: Color,
    ){

    Card (
        modifier = modifier
            .height(IntrinsicSize.Min)
            .width(IntrinsicSize.Min),
        colors = CardColors(
            containerColor = backgroundColor,
            contentColor = CardDefaults.cardColors().contentColor,
            disabledContainerColor = CardDefaults.cardColors().disabledContainerColor,
            disabledContentColor = CardDefaults.cardColors().contentColor
        ),
        shape = RectangleShape
    ) {
        Column(
            modifier = Modifier
                .padding(5.dp)
                .weight(1f)
                .fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            HorizontalDivider()

            ReaderText(
                modifier = Modifier
                    .padding(30.dp),
                text = text,
                anchorColor = anchorColor
            )

            HorizontalDivider()
        }
    }
}

@Preview
@Composable
fun TextAlignedDisplayPreview(){
    TextAlignedDisplay(
        text = "Bea",
        anchorColor = Color.Red,
        backgroundColor = Color.Black
    )
}