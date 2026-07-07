package com.example.speedreader

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.speedreader.Composables.NavSwitchBar
import com.example.speedreader.Composables.ProgressSelector
import com.example.speedreader.Composables.TextAlignedDisplay
import com.example.speedreader.Composables.TextEditBox
import com.example.speedreader.Composables.WPMSlider

@Composable
fun ReadingScreen(
    modifier: Modifier = Modifier,
    viewmodel: ReadingViewmodel = viewModel {
        ReadingViewmodel()
    }
){
    var showTextEditor by rememberSaveable { mutableStateOf(true) }
    var viewSelected by rememberSaveable { mutableStateOf(false) }

    val userEnteredText by viewmodel.userEnteredText.collectAsStateWithLifecycle()
    val displayText by viewmodel.displayText.collectAsStateWithLifecycle()
    val wordsPerMin by viewmodel.wordsPerMin.collectAsStateWithLifecycle()
    val playState by viewmodel.playState.collectAsStateWithLifecycle()

    Scaffold(
        bottomBar = {
            NavSwitchBar(
                onTextEntryNavClick = {
                    showTextEditor = true
                    viewSelected = false
                    viewmodel.pauseWordStream()
                                      },
                onTextViewNavClick = {
                    showTextEditor = false
                    viewSelected = true
                                     },
                viewSelected = viewSelected,
            )
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .padding(paddingValues)
        ) {
            if(showTextEditor){
                TextEditBox(
                    modifier = Modifier
                        .padding(20.dp)
                        .fillMaxWidth()
                        .fillMaxHeight(),
                    text = userEnteredText,
                    onTextFieldValueChange = viewmodel::changeUserEnteredText,
                )
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                ) {
                    TextAlignedDisplay(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(4f),
                        text = displayText,
                        anchorColor = Color.Red,
                        backgroundColor = Color.Black
                    )

                    LazyColumn(
                        modifier = Modifier
                            .weight(3f)
                    ) {
                        item {
                            WPMSlider(
                                modifier = Modifier
                                    .padding(10.dp)
                                    .fillMaxWidth()
                                    .weight(1.5f),
                                wpm = wordsPerMin,
                                onWPMChange = viewmodel::changeWordsPerMin
                            )

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .weight(1.5f),
                                horizontalArrangement = Arrangement.Center
                            ) {
                                ProgressSelector(
                                    onPlayClick = viewmodel::playWordStream,
                                    onPauseClick = viewmodel::pauseWordStream,
                                    onRewindClick = {viewmodel.resetWordIndex(atStart = true)},
                                    playState = playState,
                                )
                            }
                        }
                    }
                }

            }
        }
    }

}

//@Preview
//@Composable
//fun ReadingScreenPreview(){
//    ReadingScreen()
//}