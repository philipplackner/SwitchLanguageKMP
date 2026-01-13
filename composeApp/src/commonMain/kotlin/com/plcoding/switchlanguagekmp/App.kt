package com.plcoding.switchlanguagekmp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import switchlanguagekmp.composeapp.generated.resources.Res
import switchlanguagekmp.composeapp.generated.resources.compose_multiplatform
import switchlanguagekmp.composeapp.generated.resources.hello_world
import switchlanguagekmp.composeapp.generated.resources.select_language

@Composable
@Preview
fun App() {
    MaterialTheme {
        val dataStore = rememberDataStore()
        var dropDownVisible by remember {
            mutableStateOf(false)
        }
        val viewModel = viewModel {
            LanguageViewModel(dataStore)
        }
        val languageCode by viewModel.languageCode.collectAsStateWithLifecycle()

        CompositionLocalProvider(LocalAppLocale provides languageCode) {
            Column(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .safeContentPadding()
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
            ) {
                Text(
                    text = stringResource(Res.string.hello_world)
                )
                Box {
                    TextButton(
                        onClick = {
                            dropDownVisible = !dropDownVisible
                        }
                    ) {
                        Text(
                            text = stringResource(Res.string.select_language)
                        )
                    }
                    DropdownMenu(
                        expanded = dropDownVisible,
                        onDismissRequest = {
                            dropDownVisible = false
                        }
                    ) {
                        DropdownMenuItem(
                            text = {
                                Text(text = "English")
                            },
                            onClick = {
                                viewModel.switchLanguage("en")
                                dropDownVisible = false
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text(text = "German")
                            },
                            onClick = {
                                viewModel.switchLanguage("de")
                                dropDownVisible = false
                            }
                        )
                    }
                }
            }
        }
    }
}