package com.example.membermanagement.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import com.example.membermanagement.R;
import com.example.membermanagement.adapter.MemberAdapter;
import com.example.membermanagement.data.models.Miembro;
import com.example.membermanagement.data.repository.MemberRepository;
import com.example.membermanagement.databinding.FragmentDashboardBinding;
import com.example.membermanagement.utils.NetworkMonitor;
import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private FragmentDashboardBinding binding;
    private MemberRepository repository;
    private MemberAdapter adapter;
    private final List<Miembro> memberList = new ArrayList<>();
    private NetworkMonitor networkMonitor;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        repository = MemberRepository.getInstance();
        setupRecyclerView();
        observeData();
        observeNetwork();
    }

    private void setupRecyclerView() {
        adapter = new MemberAdapter(memberList, miembro -> {
            if (miembro.getIdMiembro() != null) navigateToDetail(miembro.getIdMiembro());
        });
        binding.rvMembers.setAdapter(adapter);
    }

    private void observeData() {
        repository.getActiveMembersCount().observe(getViewLifecycleOwner(), count -> {
            if (count != null) binding.tvActiveCount.setText(String.valueOf(count));
        });

        repository.getRecentMembers(20).observe(getViewLifecycleOwner(), miembros -> {
            if (miembros != null) {
                memberList.clear();
                memberList.addAll(miembros);
                adapter.notifyDataSetChanged();
                binding.progressBar.setVisibility(View.GONE);
            }
        });
    }

    private void navigateToDetail(String id) {
        Bundle args = new Bundle();
        args.putString("idMiembro", id);
        NavHostFragment.findNavController(this)
                .navigate(R.id.action_dashboardFragment_to_detailFragment, args);
    }

    private void observeNetwork() {
        networkMonitor = new NetworkMonitor(requireContext());
        networkMonitor.observe(getViewLifecycleOwner(), isOnline -> {
            binding.tvOfflineBanner.setVisibility(isOnline ? View.GONE : View.VISIBLE);
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (networkMonitor != null) networkMonitor.destroy();
        binding = null;
    }
}