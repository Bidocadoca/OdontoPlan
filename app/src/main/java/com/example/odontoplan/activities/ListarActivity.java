
package com.example.odontoplan.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import android.database.SQLException;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.odontoplan.R;
import com.example.odontoplan.adapter.ConsultaAdapter;
import com.example.odontoplan.dao.ConsultaDAO;
import com.example.odontoplan.model.Consulta;

import java.util.List;

public class ListarActivity extends AppCompatActivity {

    private RecyclerView rvConsultas;
    private TextView tvListaVazia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar);

        rvConsultas = findViewById(R.id.rvConsultas);
        tvListaVazia = findViewById(R.id.tvListaVazia);

        rvConsultas.setLayoutManager(new LinearLayoutManager(this));
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarConsultas();
    }

    private void carregarConsultas() {

        try {
            ConsultaDAO consultaDAO = new ConsultaDAO(this);
            List<Consulta> consultas = consultaDAO.listar();

            ConsultaAdapter adapter = new ConsultaAdapter(consultas);
            rvConsultas.setAdapter(adapter);

            if (consultas.isEmpty()) {
                tvListaVazia.setVisibility(View.VISIBLE);
                rvConsultas.setVisibility(View.GONE);
            } else {
                tvListaVazia.setVisibility(View.GONE);
                rvConsultas.setVisibility(View.VISIBLE);
            }

        } catch (SQLException e) {
            Log.e("OdontoPlan", "Erro ao listar consultas", e);
            Toast.makeText(this, "Erro ao acessar o banco de dados.", Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            Log.e("OdontoPlan", "Erro inesperado ao listar consultas", e);
            Toast.makeText(this, "Ocorreu um erro inesperado.", Toast.LENGTH_LONG).show();
        }
    }
}
