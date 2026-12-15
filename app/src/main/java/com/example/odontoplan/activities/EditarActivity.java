
package com.example.odontoplan.activities;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Toast;
import android.database.SQLException;
import android.util.Log;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import java.util.Calendar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import com.example.odontoplan.R;
import com.example.odontoplan.dao.ConsultaDAO;
import com.example.odontoplan.model.Consulta;
import com.example.odontoplan.validation.ConsultaValidator;
import com.example.odontoplan.validation.DadosInvalidosException;

public class EditarActivity extends AppCompatActivity {

    private EditText etNome;
    private EditText etTelefone;
    private EditText etProcedimento;
    private EditText etData;
    private EditText etHorario;
    private Spinner spStatus;

    private ConsultaDAO consultaDAO;
    private Consulta consulta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        etNome = findViewById(R.id.etNomePaciente);
        etTelefone = findViewById(R.id.etTelefone);
        etProcedimento = findViewById(R.id.etProcedimento);
        etData = findViewById(R.id.etData);
        etHorario = findViewById(R.id.etHorario);
        etData.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            new DatePickerDialog(this, (view, ano, mes, dia) -> {
                etData.setText(String.format("%02d/%02d/%04d", dia, mes + 1, ano));
            }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
        });

        etHorario.setOnClickListener(v -> {
            Calendar c = Calendar.getInstance();

            new TimePickerDialog(this, (view, hora, minuto) -> {
                etHorario.setText(String.format("%02d:%02d", hora, minuto));
            }, c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE), true).show();
        });
        spStatus = findViewById(R.id.spStatus);

        String[] opcoesStatus = {
                "Agendado",
                "Em andamento",
                "Concluído",
                "Cancelado"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                opcoesStatus
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spStatus.setAdapter(adapter);

        int consultaId = getIntent().getIntExtra("consulta_id", -1);

        consultaDAO = new ConsultaDAO(this);

        try {
            consulta = consultaDAO.buscarPorId(consultaId);
        } catch (SQLException e) {
            Log.e("OdontoPlan", "Erro ao buscar consulta", e);
            Toast.makeText(this, "Erro ao acessar o banco de dados.", Toast.LENGTH_LONG).show();
            finish();
            return;
        } catch (Exception e) {
            Log.e("OdontoPlan", "Erro inesperado ao buscar consulta", e);
            Toast.makeText(this, "Ocorreu um erro inesperado.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        if (consulta == null) {
            Toast.makeText(this, "Consulta não encontrada.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        etNome.setText(consulta.getNomePaciente());
        etTelefone.setText(consulta.getTelefone());
        etProcedimento.setText(consulta.getProcedimento());
        etData.setText(consulta.getData());
        etHorario.setText(consulta.getHorario());

        for (int i = 0; i < opcoesStatus.length; i++) {
            if (opcoesStatus[i].equals(consulta.getStatus())) {
                spStatus.setSelection(i);
                break;
            }
        }

        Button btnAtualizar = findViewById(R.id.btnAtualizarConsulta);

        btnAtualizar.setOnClickListener(v -> {

            String nome = etNome.getText().toString().trim();
            String telefone = etTelefone.getText().toString().trim();
            String procedimento = etProcedimento.getText().toString().trim();
            String data = etData.getText().toString().trim();
            String horario = etHorario.getText().toString().trim();
            String statusSelecionado = spStatus.getSelectedItem().toString();

            try {
                ConsultaValidator.validarConsulta(
                        nome,
                        telefone,
                        procedimento,
                        data,
                        horario,
                        statusSelecionado
                );

                Consulta consultaAtualizada = new Consulta(
                        consulta.getId(),
                        nome,
                        telefone,
                        procedimento,
                        data,
                        horario,
                        statusSelecionado
                );

                int resultado = consultaDAO.atualizar(consultaAtualizada);

                if (resultado > 0) {
                    Toast.makeText(this, "Consulta atualizada com sucesso!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(this, "Não foi possível atualizar a consulta.", Toast.LENGTH_SHORT).show();
                }

            } catch (DadosInvalidosException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();

            } catch (SQLException e) {
                Log.e("OdontoPlan", "Erro ao atualizar consulta", e);
                Toast.makeText(this, "Erro no banco de dados ao atualizar.", Toast.LENGTH_LONG).show();

            } catch (Exception e) {
                Log.e("OdontoPlan", "Erro inesperado ao atualizar consulta", e);
                Toast.makeText(this, "Ocorreu um erro inesperado.", Toast.LENGTH_LONG).show();
            }
        });

        Button btnExcluir = findViewById(R.id.btnExcluirConsulta);

        btnExcluir.setOnClickListener(v -> {

            new AlertDialog.Builder(this)
                    .setTitle("Excluir consulta")
                    .setMessage("Tem certeza de que deseja excluir esta consulta?")
                    .setNegativeButton("Cancelar", (dialog, which) -> dialog.dismiss())
                    .setPositiveButton("Excluir", (dialog, which) -> {

                        try {
                            int resultado = consultaDAO.excluir(consulta.getId());

                            if (resultado > 0) {
                                Toast.makeText(this, "Consulta excluída com sucesso!", Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                Toast.makeText(this, "Não foi possível excluir a consulta.", Toast.LENGTH_SHORT).show();
                            }

                        } catch (SQLException e) {
                            Log.e("OdontoPlan", "Erro ao excluir consulta", e);
                            Toast.makeText(this, "Erro no banco de dados ao excluir.", Toast.LENGTH_LONG).show();

                        } catch (Exception e) {
                            Log.e("OdontoPlan", "Erro inesperado ao excluir consulta", e);
                            Toast.makeText(this, "Ocorreu um erro inesperado.", Toast.LENGTH_LONG).show();
                        }
                    })
                    .show();
        });
    }
}
