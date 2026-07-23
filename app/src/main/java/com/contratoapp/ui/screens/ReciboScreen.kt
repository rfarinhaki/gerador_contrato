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
import androidx.compose.material.icons.filled.Receipt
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
import com.contratoapp.data.Recibo
import com.contratoapp.util.formatCpf

@Composable
fun ReciboScreen(
    recibo: Recibo,
    onReciboChange: (Recibo) -> Unit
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
                    imageVector = Icons.Default.Receipt,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Dados do Recibo",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "Informações de pagamento",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Contratado (prestador do serviço)
        CustomTextField(
            value = recibo.contratado,
            onValueChange = { onReciboChange(recibo.copy(contratado = it)) },
            label = "Contratado (Prestador)",
            placeholder = "Nome do contratado"
        )

        Spacer(modifier = Modifier.height(12.dp))

        // CPF do Contratado com formatação
        var cpfContratadoField by remember { mutableStateOf(TextFieldValue(recibo.cpfContratado)) }
        OutlinedTextField(
            value = cpfContratadoField,
            onValueChange = { newValue ->
                cpfContratadoField = formatCpf(newValue)
                onReciboChange(recibo.copy(cpfContratado = cpfContratadoField.text))
            },
            label = { Text("CPF do Contratado") },
            placeholder = { Text("000.000.000-00", color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedLabelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Contratante (cliente)
        CustomTextField(
            value = recibo.contratante,
            onValueChange = { onReciboChange(recibo.copy(contratante = it)) },
            label = "Contratante (Cliente)",
            placeholder = "Nome do contratante"
        )

        Spacer(modifier = Modifier.height(12.dp))

        // CPF do Contratante com formatação
        var cpfContratanteField by remember { mutableStateOf(TextFieldValue(recibo.cpfContratante)) }
        OutlinedTextField(
            value = cpfContratanteField,
            onValueChange = { newValue ->
                cpfContratanteField = formatCpf(newValue)
                onReciboChange(recibo.copy(cpfContratante = cpfContratanteField.text))
            },
            label = { Text("CPF do Contratante") },
            placeholder = { Text("000.000.000-00", color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)) },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.surfaceVariant,
                focusedLabelColor = MaterialTheme.colorScheme.primary
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Valor do Pedido and Entrega/Retirada in a row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CustomTextField(
                value = recibo.valorPedido,
                onValueChange = { onReciboChange(recibo.copy(valorPedido = it)) },
                label = "Valor do Pedido",
                placeholder = "R$ 0,00",
                modifier = Modifier.weight(1f)
            )
            CustomTextField(
                value = recibo.valorEntrega,
                onValueChange = { onReciboChange(recibo.copy(valorEntrega = it)) },
                label = "Entrega/Retirada",
                placeholder = "R$ 0,00",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Valor total and Forma de Pagamento in a row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            CustomTextField(
                value = recibo.valor,
                onValueChange = { onReciboChange(recibo.copy(valor = it)) },
                label = "Valor Total",
                placeholder = "R$ 0,00",
                modifier = Modifier.weight(1f)
            )
            CustomTextField(
                value = recibo.formaPagamento,
                onValueChange = { onReciboChange(recibo.copy(formaPagamento = it)) },
                label = "Forma de Pagamento",
                placeholder = "PIX, Cartão, Dinheiro",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Observações do recibo (multiline - campo maior)
        OutlinedTextField(
            value = recibo.observacoes,
            onValueChange = { onReciboChange(recibo.copy(observacoes = it)) },
            label = { Text("Observações do Recibo") },
            placeholder = { Text(
                "Ex: O modelo em questão deverá ser escolhido até DD/MM...",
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
