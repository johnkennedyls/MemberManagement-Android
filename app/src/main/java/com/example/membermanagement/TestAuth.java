package com.example.membermanagement;

import android.util.Log;
import com.google.firebase.auth.FirebaseAuth;

public class TestAuth {
    public static void verifyAuth() {
        FirebaseAuth auth = FirebaseAuth.getInstance();
        Log.d("FIREBASE_AUTH", "✅ FirebaseAuth está listo: " + (auth != null));

        // Verificar si hay usuario logueado
        if (auth.getCurrentUser() != null) {
            Log.d("FIREBASE_AUTH", "👤 Usuario actual: " + auth.getCurrentUser().getEmail());
        } else {
            Log.d("FIREBASE_AUTH", "🔓 No hay usuario autenticado aún");
        }
    }
}