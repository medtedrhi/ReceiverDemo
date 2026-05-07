package com.example.receiverdemo;

import android.content.Intent; // Importe Intent pour envoyer des broadcasts.
import android.content.IntentFilter; // Importe IntentFilter pour filtrer les broadcasts reçus.
import android.os.Build; // Importe Build pour gérer les différences entre versions Android.
import android.os.Bundle; // Importe Bundle pour récupérer l’état de l’Activity.
import android.widget.Button; // Importe Button pour gérer les boutons de l’interface.
import android.widget.TextView; // Importe TextView pour afficher le statut.
import android.widget.Toast; // Importe Toast pour afficher des messages rapides.

import androidx.appcompat.app.AppCompatActivity; // Importe AppCompatActivity pour créer l’Activity principale.

public class MainActivity extends AppCompatActivity { // Déclare l’activité principale de l’application.

    private AirplaneModeReceiver airplaneReceiver; // Déclare le receiver dynamique pour le mode avion.

    private boolean isReceiverRegistered = false; // Indique si le receiver dynamique est actuellement enregistré.

    private Button btnToggleAirplane; // Bouton pour activer ou désactiver le receiver du mode avion.

    private Button btnSendCustom; // Bouton pour envoyer un broadcast custom.

    private TextView tvStatus; // TextView qui affiche l’état du receiver dynamique.

    @Override // Indique que cette méthode redéfinit onCreate.
    protected void onCreate(Bundle savedInstanceState) { // Méthode appelée au lancement de l’Activity.

        super.onCreate(savedInstanceState); // Appelle le comportement normal de la classe parente.

        setContentView(R.layout.activity_main); // Lie cette Activity au fichier XML activity_main.xml.

        airplaneReceiver = new AirplaneModeReceiver(); // Crée une instance du receiver dynamique.

        tvStatus = findViewById(R.id.tvStatus); // Récupère le TextView depuis le layout.

        btnToggleAirplane = findViewById(R.id.btnToggleAirplane); // Récupère le bouton du receiver mode avion.

        btnSendCustom = findViewById(R.id.btnSendCustom); // Récupère le bouton du broadcast custom.

        btnToggleAirplane.setOnClickListener(v -> toggleAirplaneReceiver()); // Définit l’action du bouton mode avion.

        btnSendCustom.setOnClickListener(v -> sendCustomBroadcast()); // Définit l’action du bouton custom broadcast.
    }

    private void toggleAirplaneReceiver() { // Méthode qui active ou désactive le receiver dynamique.

        if (!isReceiverRegistered) { // Si le receiver n’est pas encore enregistré.

            IntentFilter filter = new IntentFilter(); // Crée un filtre pour choisir les broadcasts à écouter.

            filter.addAction(Intent.ACTION_AIRPLANE_MODE_CHANGED); // Ajoute l’action système du changement de mode avion.

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) { // Vérifie si l’app tourne sur Android 13 ou plus.

                registerReceiver(airplaneReceiver, filter, RECEIVER_NOT_EXPORTED); // Enregistre le receiver dynamiquement en mode non exporté.
            } else { // Cas des versions Android avant Android 13.

                registerReceiver(airplaneReceiver, filter); // Enregistre le receiver dynamiquement avec l’ancienne méthode.
            }

            isReceiverRegistered = true; // Marque le receiver comme enregistré.

            tvStatus.setText("Receiver Mode Avion : ACTIVÉ (dynamique)"); // Met à jour le texte du statut.

            btnToggleAirplane.setText("Désactiver Receiver Avion"); // Change le texte du bouton.
        } else { // Si le receiver est déjà enregistré.

            unregisterReceiver(airplaneReceiver); // Désenregistre le receiver pour arrêter l’écoute.

            isReceiverRegistered = false; // Marque le receiver comme désactivé.

            tvStatus.setText("Receiver Mode Avion : DÉSACTIVÉ"); // Met à jour le statut affiché.

            btnToggleAirplane.setText("Activer Receiver Avion"); // Remet le texte initial du bouton.
        }
    }

    private void sendCustomBroadcast() { // Méthode qui envoie un broadcast personnalisé.

        Intent intent = new Intent(this, CustomEventReceiver.class); // Crée un Intent explicite vers CustomEventReceiver.

        intent.setAction(CustomEventReceiver.ACTION_CUSTOM_EVENT); // Définit l’action personnalisée du broadcast.

        intent.putExtra("message", "Bonjour depuis le custom broadcast !"); // Ajoute un message dans le broadcast.

        sendBroadcast(intent); // Envoie le broadcast à Android.

        Toast.makeText(this, "Custom Broadcast envoyé !", Toast.LENGTH_SHORT).show(); // Confirme l’envoi avec un Toast.
    }

    @Override // Indique que cette méthode redéfinit onDestroy.
    protected void onDestroy() { // Méthode appelée quand l’Activity est détruite.

        if (isReceiverRegistered) { // Vérifie si le receiver dynamique est encore actif.

            unregisterReceiver(airplaneReceiver); // Désenregistre le receiver pour éviter une fuite mémoire.

            isReceiverRegistered = false; // Met à jour l’état du receiver.
        }

        super.onDestroy(); // Appelle le comportement normal de destruction de l’Activity.
    }
}
