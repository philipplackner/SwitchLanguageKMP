package com.plcoding.switchlanguagekmp

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

@Composable
expect fun rememberDataStore(): DataStore<Preferences>