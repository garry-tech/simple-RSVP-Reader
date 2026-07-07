package com.example.speedreader.Composables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.DesktopWindows
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Tab
import androidx.compose.material.icons.filled.ViewModule
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.stringResource
import speedreader.shared.generated.resources.Res
import speedreader.shared.generated.resources.editTextNavLabel
import speedreader.shared.generated.resources.viewTextNavLabel

@Composable
fun NavSwitchBar(
    modifier: Modifier = Modifier,
    onTextEntryNavClick: () -> Unit,
    onTextViewNavClick: () -> Unit,
    viewSelected: Boolean = false,
){
    NavigationBar(
        modifier = modifier,
        windowInsets = NavigationBarDefaults.windowInsets
    ){
        NavigationBarItem(
            selected = !viewSelected,
            icon = {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = null
                )
            },
            onClick = onTextEntryNavClick,
            label = {Text(stringResource(Res.string.editTextNavLabel))}
        )
        NavigationBarItem(
            selected = viewSelected,
            icon = {
                Icon(
                    imageVector = Icons.Default.Abc,
                    contentDescription = null
                )
            },
            onClick = onTextViewNavClick,
            label = {Text(stringResource(Res.string.viewTextNavLabel))}
        )
    }
}

@Preview
@Composable
fun NavSwitchBarPreview(){
    NavSwitchBar(
        onTextViewNavClick = {},
        onTextEntryNavClick = {}
    )
}