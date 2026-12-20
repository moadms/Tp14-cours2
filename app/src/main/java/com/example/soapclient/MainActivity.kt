package com.example.soapclient

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.soapclient.ws.SoapService
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {
    private val soapService = SoapService()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val statusView = TextView(this).apply { text = "Chargement des comptes SOAP..." }
        setContentView(statusView)

        thread {
            val result = try {
                val comptes = soapService.getComptes()
                "Comptes reçus (${comptes.size}) :\n" + comptes.joinToString("\n") { "#${it.id} - ${it.type} : ${it.solde} DH" }
            } catch (e: Exception) {
                "Erreur SOAP : ${e.message}"
            }
            runOnUiThread { statusView.text = result }
        }
    }
}
