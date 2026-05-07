package com.example.receiverdemo;

import android.content.BroadcastReceiver; // Importe BroadcastReceiver pour créer un receiver custom.
import android.content.Context; // Importe Context pour afficher un Toast.
import android.content.Intent; // Importe Intent pour lire les données du broadcast.
import android.widget.Toast; // Importe Toast pour afficher le message reçu.

public class CustomEventReceiver extends BroadcastReceiver { // Déclare un receiver qui reçoit un broadcast personnalisé.

    public static final String ACTION_CUSTOM_EVENT = "com.example.receiverdemo.CUSTOM_EVENT"; // Déclare l’action personnalisée du broadcast.

    @Override // Indique que cette méthode redéfinit onReceive.
    public void onReceive(Context context, Intent intent) { // Méthode appelée quand le broadcast custom est reçu.

        if (intent == null) { // Vérifie que l’Intent reçu n’est pas null.
            return; // Stoppe l’exécution si l’Intent est invalide.
        }

        if (ACTION_CUSTOM_EVENT.equals(intent.getAction())) { // Vérifie que l’action reçue correspond au broadcast custom.

            String message = intent.getStringExtra("message"); // Récupère le message envoyé depuis MainActivity.

            if (message == null) { // Vérifie si le message est absent.
                message = "Aucun message reçu"; // Définit un message par défaut.
            }

            Toast.makeText(context, "Custom reçu : " + message, Toast.LENGTH_LONG).show(); // Affiche le message reçu dans un Toast.
        }
    }
}
