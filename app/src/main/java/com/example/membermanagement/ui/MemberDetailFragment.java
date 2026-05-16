package com.example.membermanagement.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.example.membermanagement.R;
import com.example.membermanagement.databinding.FragmentMemberDetailBinding;
import com.example.membermanagement.databinding.ItemDetailRowBinding;
import com.google.firebase.firestore.FirebaseFirestore;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

public class MemberDetailFragment extends Fragment {

    private FragmentMemberDetailBinding binding;
    private FirebaseFirestore db;
    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentMemberDetailBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db = FirebaseFirestore.getInstance();
        String memberId = getArguments() != null ? getArguments().getString("idMiembro") : null;
        if (memberId != null) loadMemberData(memberId);
    }

    private void loadMemberData(String id) {
        binding.progressDetail.setVisibility(View.VISIBLE);
        db.collection("miembros").document(id).get()
                .addOnSuccessListener(doc -> {
                    binding.progressDetail.setVisibility(View.GONE);
                    if (doc.exists()) bindUI(doc.getData());
                })
                .addOnFailureListener(e -> {
                    binding.progressDetail.setVisibility(View.GONE);
                    // En producción: mostrar Snackbar con error
                });
    }

    private void bindUI(Map<String, Object> data) {
        String names = getStringSafe(data, "nombres");
        String surnames = getStringSafe(data, "apellidos");
        binding.tvName.setText(names + " " + surnames);
        binding.tvCedula.setText("CC: " + getStringSafe(data, "numCedula"));
        binding.tvStatus.setText("🟢 " + getStringSafe(data, "estado", "ACTIVO").toUpperCase());

        String photoUrl = getStringSafe(data, "fotoCedulaUrl");
        if (!photoUrl.isEmpty()) {
            Glide.with(this).load(photoUrl).circleCrop().placeholder(R.color.primary_green_light).into(binding.ivCedula);
        }

        // Enlazar filas con ViewBinding
        setRow(binding.rowBirth, "Fecha Nacimiento:", formatDate(data.get("fechaNacimiento")));
        setRow(binding.rowGender, "Género:", getStringSafe(data, "genero"));
        setRow(binding.rowAddress, "Dirección:", getStringSafe(data, "direccion"));
        setRow(binding.rowValidity, "Vigencia Cédula:", formatDate(data.get("vigenciaCedula")));
        setRow(binding.rowRegDate, "Fecha Registro:", formatDate(data.get("fechaRegistro")));
    }

    private void setRow(ItemDetailRowBinding rowBinding, String label, String value) {
        rowBinding.tvLabel.setText(label);
        rowBinding.tvValue.setText(value);
    }

    private String getStringSafe(Map<String, Object> data, String key) {
        return getStringSafe(data, key, "No especificado");
    }
    private String getStringSafe(Map<String, Object> data, String key, String def) {
        Object val = data.get(key);
        return val != null ? val.toString() : def;
    }

    private String formatDate(Object val) {
        if (val instanceof com.google.firebase.Timestamp) return sdf.format(((com.google.firebase.Timestamp) val).toDate());
        if (val instanceof Date) return sdf.format((Date) val);
        return "No disponible";
    }

    @Override
    public void onDestroyView() { super.onDestroyView(); binding = null; }
}