
package com.example.odontoplan.activities;

import android.os.Bundle;
import android.database.SQLException;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import java.util.Calendar;
import java.util.Locale;
import androidx.appcompat.app.AppCompatActivity;

import com.example.odontoplan.R;
import com.example.odontoplan.dao.ConsultaDAO;
import com.example.odontoplan.model.Consulta;
import com.example.odontoplan.validation.ConsultaValidator;
import com.example.odontoplan.validation.DadosInvalidosException;

public class CadastroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro);

        Spinner spStatus = findViewById(R.id.spStatus);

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

        Button btnSalvar = findViewById(R.id.btnSalvarConsulta);

        EditText etNome = findViewById(R.id.etNomePaciente);
        EditText etTelefone = findViewById(R.id.etTelefone);
        EditText etProcedimento = findViewById(R.id.etProcedimento);
        EditText etData = findViewById(R.id.etData);
        EditText etHorario = findViewById(R.id.etHorario);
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

        ConsultaDAO consultaDAO = new ConsultaDAO(this);

        btnSalvar.setOnClickListener(v -> {

            String nome = etNome.getText().toString().trim();
            String telefone = etTelefone.getText().toString().trim();
            String procedimento = etProcedimento.getText().toString().trim();
            String data = etData.getText().toString().trim();
            String horario = etHorario.getText().toString().trim();
            String statusSelecionado = spStatus.getSelectedItem().toString();

            try {
                ConsultaValidator.validarConsulta(
                        nome, telefone, procedimento, data, horario, statusSelecionado
                );

                Consulta consulta = new Consulta(
                        0, nome, telefone, procedimento, data, horario, statusSelecionado
                );

                long resultado = consultaDAO.cadastrar(consulta);

                if (resultado != -1) {
                    Toast.makeText(this, "Consulta cadastrada com sucesso!", Toast.LENGTH_SHORT).show();

                    etNome.setText("");
                    etTelefone.setText("");
                    etProcedimento.setText("");
                    etData.setText("");
                    etHorario.setText("");
                    spStatus.setSelection(0);

                } else {
                    Toast.makeText(this, "Não foi possível cadastrar a consulta.", Toast.LENGTH_SHORT).show();
                }

            } catch (DadosInvalidosException e) {
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();

            } catch (SQLException e) {
                Log.e("OdontoPlan", "Erro ao cadastrar consulta", e);
                Toast.makeText(this, "Erro no banco de dados ao cadastrar.", Toast.LENGTH_LONG).show();

            } catch (Exception e) {
                Log.e("OdontoPlan", "Erro inesperado ao cadastrar consulta", e);
                Toast.makeText(this, "Ocorreu um erro inesperado.", Toast.LENGTH_LONG).show();
            }
        });
    }
}
