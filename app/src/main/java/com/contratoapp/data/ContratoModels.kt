package com.contratoapp.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

data class Contratante(
    val nome: String = "",
    val cpf: String = "",
    val telefone: String = "",
    val email: String = "",
    val endereco: String = ""
)

data class Evento(
    val tipo: String = "",
    val data: String = "",
    val horario: String = "",
    val numConvidados: String = "",
    val localCerimonia: String = "",
    val localEvento: String = "",
    val endereco: String = "",
    val observacoes: String = ""
)

data class Recibo(
    val contratado: String = "",
    val cpfContratado: String = "",
    val contratante: String = "",
    val cpfContratante: String = "",
    val valorPedido: String = "",
    val valorEntrega: String = "",
    val valor: String = "",
    val formaPagamento: String = "",
    val observacoes: String = ""
)

class ContratoState {
    var contratante by mutableStateOf(Contratante())
        private set
    var evento by mutableStateOf(Evento())
        private set
    var recibo by mutableStateOf(Recibo())
        private set

    fun updateContratante(contratante: Contratante) {
        this.contratante = contratante
    }

    fun updateEvento(evento: Evento) {
        this.evento = evento
    }

    fun updateRecibo(recibo: Recibo) {
        this.recibo = recibo
    }
}
