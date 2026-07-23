package com.contratoapp.util

import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.TextFieldValue

/**
 * Format CPF: xxx.xxx.xxx-xx
 */
fun formatCpf(input: TextFieldValue): TextFieldValue {
    val digits = input.text.filter { it.isDigit() }.take(11)
    val formatted = buildString {
        for (i in digits.indices) {
            append(digits[i])
            when (i) {
                2 -> append(".")
                5 -> append(".")
                8 -> append("-")
            }
        }
    }
    return TextFieldValue(
        text = formatted,
        selection = TextRange(formatted.length)
    )
}

/**
 * Format phone: (xx)xxxxx-xxxx
 */
fun formatPhone(input: TextFieldValue): TextFieldValue {
    val digits = input.text.filter { it.isDigit() }.take(11)
    val formatted = buildString {
        if (digits.isNotEmpty()) append("(")
        for (i in digits.indices) {
            append(digits[i])
            when (i) {
                1 -> append(")")
                6 -> append("-")
            }
        }
    }
    return TextFieldValue(
        text = formatted,
        selection = TextRange(formatted.length)
    )
}

/**
 * Format date: xx/xx/xxxx
 */
fun formatDate(input: TextFieldValue): TextFieldValue {
    val digits = input.text.filter { it.isDigit() }.take(8)
    val formatted = buildString {
        for (i in digits.indices) {
            append(digits[i])
            when (i) {
                1 -> append("/")
                3 -> append("/")
            }
        }
    }
    return TextFieldValue(
        text = formatted,
        selection = TextRange(formatted.length)
    )
}

/**
 * Format time: xx:xx
 */
fun formatTime(input: TextFieldValue): TextFieldValue {
    val digits = input.text.filter { it.isDigit() }.take(4)
    val formatted = buildString {
        for (i in digits.indices) {
            append(digits[i])
            if (i == 1) append(":")
        }
    }
    return TextFieldValue(
        text = formatted,
        selection = TextRange(formatted.length)
    )
}
