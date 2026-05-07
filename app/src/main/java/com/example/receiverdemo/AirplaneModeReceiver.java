package com.example.receiverdemo;

import android.content.BroadcastReceiver; // Importe la classe de base utilisée pour créer un BroadcastReceiver.
import android.content.Context; // Importe Context pour accéder aux ressources et services Android.
import android.content.Intent; // Importe Intent pour lire l’action et les données du broadcast reçu.
import android.widget.Toast; // Importe Toast pour afficher un message court à l’utilisateur.

public class AirplaneModeReceiver extends BroadcastReceiver { // Déclare un receiver qui réagit aux broadcasts Android.

    @Override // Indique que cette méthode redéfinit la méthode onReceive de BroadcastReceiver.
    public void onReceive(Context context, Intent intent) { // Méthode appelée automatiquement quand un broadcast correspondant est reçu.

        if (intent == null) { // Vérifie que l’Intent reçu n’est pas null pour éviter un crash.
            return; // Arrête l’exécution si aucun Intent n’est disponible.
        }

        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) { // Vérifie que le broadcast concerne le changement du mode avion.

            boolean isAirplaneOn = intent.getBooleanExtra("state", false); // Récupère l’état du mode avion : true = activé, false = désactivé.

            String message = isAirplaneOn // Prépare le message selon l’état du mode avion.
                    ? "Mode Avion ACTIVÉ - Plus de connexion !" // Message affiché si le mode avion est activé.
                    : "Mode Avion DÉSACTIVÉ - Connexions rétablies"; // Message affiché si le mode avion est désactivé.

            Toast.makeText(context, message, Toast.LENGTH_LONG).show(); // Affiche le résultat à l’écran avec un Toast.
        }
    }
}
