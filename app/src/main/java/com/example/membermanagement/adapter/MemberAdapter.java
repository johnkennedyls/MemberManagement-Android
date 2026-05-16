package com.example.membermanagement.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.membermanagement.R;
import com.example.membermanagement.data.models.Miembro;
import java.util.List;

public class MemberAdapter extends RecyclerView.Adapter<MemberAdapter.ViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(Miembro member);
    }

    private final List<Miembro> memberList;
    private final OnItemClickListener listener;

    public MemberAdapter(List<Miembro> list, OnItemClickListener listener) {
        this.memberList = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_member_row, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Miembro member = memberList.get(position);
        holder.tvName.setText(member.getNombreCompleto());
        holder.tvCedula.setText("CC: " + (member.getNumCedula() != null ? member.getNumCedula() : "---"));
        holder.itemView.setOnClickListener(v -> listener.onItemClick(member));
    }

    @Override
    public int getItemCount() {
        return memberList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCedula;
        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvCedula = itemView.findViewById(R.id.tvCedula);
        }
    }
}