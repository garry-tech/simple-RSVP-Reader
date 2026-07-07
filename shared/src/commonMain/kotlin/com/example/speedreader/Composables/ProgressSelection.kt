package com.example.speedreader.Composables

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FastRewind
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.stringResource
import speedreader.shared.generated.resources.Res
import speedreader.shared.generated.resources.playButtonDescriptor
import speedreader.shared.generated.resources.rewindButtonDescriptor

@Composable
fun ProgressSelector(
    modifier: Modifier = Modifier,
    onPlayClick: () -> Unit, // when the play symbol is clicked (should start reading and show pause symbol)
    onPauseClick: () -> Unit, // when the pause symbol is clicked (should pause reading and show play symbol)
    onRewindClick: () -> Unit,
    playState: Boolean
){

    Row(
        modifier = modifier
    ) {
        IconButton(
            onClick = onRewindClick
        ){
            Icon(
                imageVector = Icons.Default.FastRewind,
                contentDescription = stringResource(Res.string.rewindButtonDescriptor)
            )
        }

        FilledIconButton(
            {
                if(playState){
                    onPauseClick()
                } else {
                    onPlayClick()
                }
            }
        ){
            if(playState){
                Icon(
                    imageVector = Icons.Default.Pause,
                    contentDescription = stringResource(Res.string.playButtonDescriptor)
                )
            } else {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = stringResource(Res.string.playButtonDescriptor)
                )
            }
        }
    }
}

@Preview
@Composable
fun ProgressSelectorPreview(){
    var progressToggle by rememberSaveable{ mutableStateOf(false)}

    ProgressSelector(
        onPlayClick = {progressToggle = !progressToggle},
        onPauseClick = {progressToggle = !progressToggle},
        onRewindClick = {},
        playState = progressToggle,
    )
}