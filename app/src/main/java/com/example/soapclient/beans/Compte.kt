package com.example.soapclient.beans

data class Compte(
    val id: Long,
    val solde: Double,
    val dateCreation: String,
    val type: String
)
