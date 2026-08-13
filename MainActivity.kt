package com.example.hud_saude

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class TelaSaude {
    MENU,
    CALCULAR_IMC,
    META_AGUA
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var telaAtual by remember {
                mutableStateOf(TelaSaude.MENU)
            }

            when (telaAtual) {
                TelaSaude.MENU -> {
                    TelaMenu(
                        onNavegar = { destino ->
                            telaAtual = destino
                        }
                    )
                }

                TelaSaude.CALCULAR_IMC -> {
                    TelaIMC(
                        onVoltar = {
                            telaAtual = TelaSaude.MENU
                        }
                    )
                }

                TelaSaude.META_AGUA -> {
                    TelaAgua(
                        onVoltar = {
                            telaAtual = TelaSaude.MENU
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TelaMenu(
    onNavegar: (TelaSaude) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Hub de Saúde",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                onNavegar(TelaSaude.CALCULAR_IMC)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular IMC")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                onNavegar(TelaSaude.META_AGUA)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Meta de Água")
        }
    }
}

@Composable
fun TelaIMC(
    onVoltar: () -> Unit
) {
    var peso by remember {
        mutableStateOf("")
    }

    var altura by remember {
        mutableStateOf("")
    }

    val pesoValor = peso.toDoubleOrNull() ?: 0.0
    val alturaValor = altura.toDoubleOrNull() ?: 0.0

    val imc = if (alturaValor > 0) {
        pesoValor / (alturaValor * alturaValor)
    } else {
        0.0
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Calculadora de IMC",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = peso,
            onValueChange = {
                peso = it
            },
            label = {
                Text("Peso em Kg")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = altura,
            onValueChange = {
                altura = it
            },
            label = {
                Text("Altura em Metros")
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "IMC: %.2f".format(imc),
            fontSize = 22.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onVoltar
        ) {
            Text("Voltar")
        }
    }
}

@Composable
fun TelaAgua(
    onVoltar: () -> Unit
) {
    var copos by remember {
        mutableStateOf(0)
    }

    val totalMl = copos * 250

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Meta de Água",
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Copos consumidos: $copos",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Total ingerido: ${totalMl}ml",
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                copos++
            }
        ) {
            Text("Beber 1 Copo")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onVoltar
        ) {
            Text("Voltar")
        }
    }
}