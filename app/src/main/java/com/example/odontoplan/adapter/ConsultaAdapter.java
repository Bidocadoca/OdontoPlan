package com.example.odontoplan.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.odontoplan.R;
import com.example.odontoplan.activities.EditarActivity;
import com.example.odontoplan.model.Consulta;

import java.util.List;

public class ConsultaAdapter extends RecyclerView.Adapter<ConsultaAdapter.ConsultaViewHolder> {

    private List<Consulta> consultas;

    public static class ConsultaViewHolder extends RecyclerView.ViewHolder {

        TextView tvNomePaciente;
        TextView tvProcedimento;
        TextView tvDataHorario;
        TextView tvStatus;

        public ConsultaViewHolder(@NonNull View itemView) {
            super(itemView);

            tvNomePaciente = itemView.findViewById(R.id.tvNomePaciente);
            tvProcedimento = itemView.findViewById(R.id.tvProcedimento);
            tvDataHorario = itemView.findViewById(R.id.tvDataHorario);
            tvStatus = itemView.findViewById(R.id.tvStatus);
        }
    }

    public ConsultaAdapter(List<Consulta> consultas) {
        this.consultas = consultas;
    }

    @NonNull
    @Override
    public ConsultaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_consulta, parent, false);

        return new ConsultaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ConsultaViewHolder holder, int position) {

        Consulta consulta = consultas.get(position);

        holder.tvNomePaciente.setText(consulta.getNomePaciente());
        holder.tvProcedimento.setText(consulta.getProcedimento());
        holder.tvDataHorario.setText(
                consulta.getData() + " às " + consulta.getHorario()
        );
        holder.tvStatus.setText(consulta.getStatus());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), EditarActivity.class);
            intent.putExtra("consulta_id", consulta.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return consultas.size();
    }
}