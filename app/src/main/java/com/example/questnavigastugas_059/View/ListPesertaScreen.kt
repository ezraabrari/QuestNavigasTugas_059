package com.example.questnavgasi_tugas_059.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.questnavigastugas_059.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListPesertaScreen(
    onBackClick: () -> Unit,
    onNextClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.daftar_peserta)) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF9575CD),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNextClick,
                containerColor = Color(0xFF7E57C2)
            ) {
                Text("+", color = Color.White, fontSize = 24.sp)
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Nama Lengkap
            DataCard(
                label = stringResource(R.string.nama_lengkap),
                value = "Mutya Az Zahrani"
            )

            // Jenis Kelamin
            DataCard(
                label = stringResource(R.string.jenis_kelamin),
                value = "Perempuan"
            )

            // Status Kawin
            DataCard(
                label = stringResource(R.string.status_kawin),
                value = "Lajang"
            )

            // Alamat
            DataCard(
                label = stringResource(R.string.alamat),
                value = "Jl. Mawar No. 5, Bandung"
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onBackClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray)
            ) {
                Text(stringResource(R.string.kembali))
            }
        }
    }
}

@Composable
fun DataCard(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEDE7F6)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = label,
                fontSize = 14.sp,
                color = Color(0xFF5E35B1),
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(6.dp))
            val cursiveFont = FontFamily(Font(R.font.dancingscriptregular))
            Text(
                text = value,
                fontSize = 16.sp,
                color = Color.DarkGray,
                fontFamily = cursiveFont
            )
        }
    }
}
