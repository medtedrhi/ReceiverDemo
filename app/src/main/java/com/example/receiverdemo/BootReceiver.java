package com.example.receiverdemo;

import android.content.BroadcastReceiver; // Importe la classe BroadcastReceiver.
import android.content.Context; // Importe Context pour utiliser les fonctionnalités Android.
import android.content.Intent; // Importe Intent pour identifier l’action reçue.
import android.widget.Toast; // Importe Toast pour afficher un message simple.

public class BootReceiver extends BroadcastReceiver { // Déclare un receiver statique pour le démarrage du téléphone.

    @Override // Indique que cette méthode redéfinit onReceive.
    public void onReceive(Context context, Intent intent) { // Méthode appelée quand le système envoie BOOT_COMPLETED.

        if (intent == null) { // Vérifie si l’Intent est null.
            return; // Arrête le receiver si l’Intent est invalide.
        }

        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) { // Vérifie que l’action reçue est bien BOOT_COMPLETED.

            Toast.makeText(context, "Téléphone démarré - Receiver statique activé !", Toast.LENGTH_LONG).show(); // Affiche un message après le démarrage.
        }
    }
}
