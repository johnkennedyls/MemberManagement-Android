package com.example.membermanagement.ui;

import static android.content.Context.MODE_PRIVATE;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.example.membermanagement.R;
import com.example.membermanagement.databinding.FragmentSettingsBinding;
import com.google.firebase.auth.FirebaseAuth;

public class SettingsFragment extends Fragment {

    private FragmentSettingsBinding binding;
    private FirebaseAuth mAuth;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentSettingsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        mAuth = FirebaseAuth.getInstance();
        loadVersion();
        loadThemePreference();
        setupListeners();
    }

    private void loadVersion() {
        try {
            String version = requireContext().getPackageManager().getPackageInfo(requireContext().getPackageName(), 0).versionName;
            binding.tvVersion.setText("Versión: " + version);
        } catch (Exception e) {
            binding.tvVersion.setText("Versión: 1.0.0");
        }
    }

    private void loadThemePreference() {
        boolean isDark = requireContext().getSharedPreferences("app_prefs", MODE_PRIVATE).getBoolean("dark_mode", false);
        binding.swDarkMode.setChecked(isDark);
    }

    private void setupListeners() {
        binding.swDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {
            AppCompatDelegate.setDefaultNightMode(isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
            requireContext().getSharedPreferences("app_prefs", MODE_PRIVATE).edit().putBoolean("dark_mode", isChecked).apply();
        });

        binding.btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            requireContext().getSharedPreferences("app_prefs", MODE_PRIVATE).edit().clear().apply();
            NavHostFragment.findNavController(this).navigate(R.id.action_settingsFragment_to_loginFragment);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}