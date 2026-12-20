# TP 14 : Client SOAP Android Kotlin avec KSOAP2

> **Cours :** Architecture Microservices : Conception, Déploiement et Orchestration  
> **Auteur :** Moad Moussaoui

## Objectifs
- Consommer le Web Service SOAP `BanqueWS` (TP 13, `http://10.0.2.2:8082/services/ws?wsdl`) depuis une application Android Kotlin.
- Utiliser la bibliothèque **KSOAP2** (`SoapObject`, `SoapSerializationEnvelope`, `HttpTransportSE`) pour appeler `getComptes`, `createCompte` et `deleteCompte`.

## Prérequis & Exécution
1. Démarrer le backend SOAP **TP 13** (`Tp13-cours2` sur le port `8082`).
2. Ouvrir `Tp14-cours2` dans **Android Studio** et lancer sur un émulateur Android (`10.0.2.2` pointe vers `localhost` de la machine hôte).
