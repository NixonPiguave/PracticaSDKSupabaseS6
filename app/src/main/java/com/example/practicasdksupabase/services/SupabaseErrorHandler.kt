package com.example.practicasdksupabase.services

import android.content.Context
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import io.github.jan.supabase.exceptions.RestException

object SupabaseErrorHandler {
    fun show(context: Context, e: Exception) {
        val (title, message) = when (e) {
            is RestException -> Pair(e.error, e.description)
            else -> Pair("Error", e.message ?: "Ocurrió un error inesperado")
        }

        MaterialAlertDialogBuilder(context)
            .setTitle(title)
            .setMessage(message)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}