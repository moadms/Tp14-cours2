package com.example.soapclient.ws

import com.example.soapclient.beans.Compte
import org.ksoap2.SoapEnvelope
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpTransportSE

class SoapService {
    companion object {
        private const val NAMESPACE = "http://ws.demo.example.com/"
        private const val URL = "http://10.0.2.2:8082/services/ws"
        private const val METHOD_GET_COMPTES = "getComptes"
        private const val METHOD_CREATE_COMPTE = "createCompte"
        private const val METHOD_DELETE_COMPTE = "deleteCompte"
    }

    fun getComptes(): List<Compte> {
        val request = SoapObject(NAMESPACE, METHOD_GET_COMPTES)
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        val transport = HttpTransportSE(URL)
        transport.call("", envelope)

        val response = envelope.bodyIn as SoapObject
        val comptes = mutableListOf<Compte>()
        for (i in 0 until response.propertyCount) {
            val item = response.getProperty(i) as SoapObject
            comptes.add(
                Compte(
                    id = item.getPropertySafelyAsString("id").toLongOrNull() ?: 0L,
                    solde = item.getPropertySafelyAsString("solde").toDoubleOrNull() ?: 0.0,
                    dateCreation = item.getPropertySafelyAsString("dateCreation"),
                    type = item.getPropertySafelyAsString("type")
                )
            )
        }
        return comptes
    }

    fun createCompte(solde: Double, type: String): Boolean {
        val request = SoapObject(NAMESPACE, METHOD_CREATE_COMPTE).apply {
            addProperty("solde", solde.toString())
            addProperty("type", type)
        }
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        val transport = HttpTransportSE(URL)
        transport.call("", envelope)
        return true
    }

    fun deleteCompte(id: Long): Boolean {
        val request = SoapObject(NAMESPACE, METHOD_DELETE_COMPTE).apply {
            addProperty("id", id)
        }
        val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11).apply {
            dotNet = false
            setOutputSoapObject(request)
        }
        val transport = HttpTransportSE(URL)
        transport.call("", envelope)
        return true
    }
}
