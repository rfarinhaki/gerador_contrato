package com.contratoapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Event
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.contratoapp.data.Evento
import com.contratoapp.util.formatDate
import com.contratoapp.util.formatTime

@Composable
fun EventoScreen(
    evento: Evento,
    onEventoChange: (Evento) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .padding(top = 8.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Header card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Default.Event,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Dados do Evento",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Informações sobre o evento",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tipo do evento
        CustomTextField(
            value = evento.tipo,
            onValueChange = { onEventoChange(evento.copy(tipo = it)) },
            label = "Tipo do Evento",
            placeholder = "Ex: Casamento, Aniversário, Formatura"
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Data and Horário in a row with formatting
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Data com formatação
            var dateField by remember { mutableStateOf(TextFieldValue(evento.data)) }
            OutlinedTextField(
                value = dateField,
                onValueChange = { newValue ->
                    dateField = formatDate(newValue)
                    onEventoChange(evento.copy(data = dateField.text))
                },
                label = { Text("Data") },
                placeholder = { Text("DD/MM/AAAA", color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
                    focusedLabelColor = MaterialTheme.colorScheme.primary
                )
            )

            // Horário com formatação
            var timeField by remember { mutableStateOf(TextFieldValue(evento.horario)) }
            OutlinedTextField(
                value = timeField,
                onValueChange = { newValue ->
                    timeField = formatTime(newValue)
                    onEventoChange(evento.copy(horario = timeField.text))
                },
                label = { Text("Horário") },
                placeholder = { Text("HH:MM", color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)) },
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
                    focusedLabelColor = MaterialTheme.colorScheme.primary
                )
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = evento.numConvidados,
            onValueChange = { onEventoChange(evento.copy(numConvidados = it)) },
            label = "Número de Convidados",
            placeholder = "Quantidade de convidados"
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = evento.localCerimonia,
            onValueChange = { onEventoChange(evento.copy(localCerimonia = it)) },
            label = "Local da Cerimônia",
            placeholder = "Nome do local da cerimônia"
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = evento.localEvento,
            onValueChange = { onEventoChange(evento.copy(localEvento = it)) },
            label = "Local do Evento",
            placeholder = "Endereço do local do evento"
        )

        Spacer(modifier = Modifier.height(12.dp))

        CustomTextField(
            value = evento.endereco,
            onValueChange = { onEventoChange(evento.copy(endereco = it)) },
            label = "Endereço do Evento",
            placeholder = "Rua, número, bairro, cidade - UF"
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Observações (multiline - campo maior)
        OutlinedTextField(
            value = evento.observacoes,
            onValueChange = { onEventoChange(evento.copy(observacoes = it)) },
            label = { Text("Observações") },
            placeholder = { Text(
                "Ex: Bolo conforme modelo escolhido, para servir X pessoas...\nA entrega será feita no local determinado até as HH:MM...",
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
            ) },
            modifier = Modifier.fillMaxWidth(),
            minLines = 5,
            maxLines = 10,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedLabelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(32.dp))
    }
}
