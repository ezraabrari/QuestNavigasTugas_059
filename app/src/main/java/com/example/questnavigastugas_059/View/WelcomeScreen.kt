package com.example.questnavigastugas_059.View

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.questnavigastugas_059.R

@file:OptIn(ExperimentalMaterial3Api::class)

@Composable
fun WelcomeScreen(
    onNextclick: () -> Unit
) {
    Scaffold(
        TopBar = {
            TopAppBar(title = { Text(stringResource(R.string.welcome_title)) })
        },

    )
}