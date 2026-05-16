package com.example.membermanagement.ui;

import static android.content.Context.MODE_PRIVATE;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.example.membermanagement.R;
import com.example.membermanagement.databinding.FragmentLoginBinding;

public class LoginFragment extends Fragment {

    private FragmentLoginBinding binding;
    private FirebaseAuth mAuth;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentLoginBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mAuth = FirebaseAuth.getInstance();
        FirebaseFirestore.getInstance(); // Inicialización para uso posterior

        setupClickListeners();
        checkAuthState();
    }

    private void setupClickListeners() {
        binding.btnLogin.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            if (!validateInputs(email, password)) return;
            if (!binding.cbConsent.isChecked()) {
                Snackbar.make(requireView(), "Debes aceptar el tratamiento de datos", Snackbar.LENGTH_LONG).show();
                return;
            }
            performLogin(email, password);
        });

        binding.tvForgotPassword.setOnClickListener(v ->
                Snackbar.make(requireView(), "Función disponible en plataforma web", Snackbar.LENGTH_LONG).show()
        );
    }

    private boolean validateInputs(String email, String password) {
        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.setError("Correo inválido");
            return false;
        }
        binding.tilEmail.setError(null);

        if (password.isEmpty() || password.length() < 6) {
            binding.tilPassword.setError("Mínimo 6 caracteres");
            return false;
        }
        binding.tilPassword.setError(null);
        return true;
    }

    private void performLogin(String email, String password) {
        showLoading(true);
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    showLoading(false);
                    if (task.isSuccessful()) {
                        saveUserId(mAuth.getCurrentUser().getUid());
                        saveConsentPreference(true);
                        navigateToDashboard();
                    } else {
                        showError("Credenciales incorrectas");
                    }
                });
    }

    private void checkAuthState() {
        if (mAuth.getCurrentUser() != null && isConsentGiven()) {
            navigateToDashboard();
        }
    }

    private void navigateToDashboard() {
        NavHostFragment.findNavController(this)
                .navigate(R.id.action_loginFragment_to_dashboardFragment);
    }

    private void showLoading(boolean show) {
        binding.progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        binding.btnLogin.setEnabled(!show);
    }

    private void showError(String message) {
        binding.tvError.setText(message);
        binding.tvError.setVisibility(View.VISIBLE);
        binding.tvError.postDelayed(() -> binding.tvError.setVisibility(View.GONE), 5000);
    }

    private void saveConsentPreference(boolean accepted) {
        requireContext().getSharedPreferences("app_prefs", MODE_PRIVATE)
                .edit().putBoolean("consentimiento_datos", accepted).apply();
    }

    private boolean isConsentGiven() {
        return requireContext().getSharedPreferences("app_prefs", MODE_PRIVATE)
                .getBoolean("consentimiento_datos", false);
    }

    private void saveUserId(String uid) {
        requireContext().getSharedPreferences("app_prefs", MODE_PRIVATE)
                .edit().putString("user_uid", uid).apply();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}