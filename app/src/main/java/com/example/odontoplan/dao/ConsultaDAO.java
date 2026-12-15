package com.example.odontoplan.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.odontoplan.database.DatabaseHelper;
import com.example.odontoplan.model.Consulta;

import java.util.ArrayList;
import java.util.List;
import android.database.Cursor;
/**
 * Classe responsável pelas operações de acesso aos dados
 * das consultas odontológicas no banco de dados.
 */
public class ConsultaDAO {
    private SQLiteDatabase banco;
    private DatabaseHelper dbHelper;


    /** Inicializa o acesso ao banco de dados. */
    public ConsultaDAO(Context context){
        dbHelper = new DatabaseHelper(context);
    }

    /** Cadastra uma nova consulta no banco de dados. */
    public long cadastrar(Consulta consulta){

        ContentValues valores = new ContentValues();

        valores.put("nome_paciente", consulta.getNomePaciente());
        valores.put("telefone", consulta.getTelefone());
        valores.put("procedimento", consulta.getProcedimento());
        valores.put("data", consulta.getData());
        valores.put("horario", consulta.getHorario());
        valores.put("status", consulta.getStatus());

        banco = dbHelper.getWritableDatabase();

        long resultado = banco.insert("consultas", null, valores);

        return resultado;
    }

    /** Retorna todas as consultas cadastradas. */
    public List<Consulta> listar() {

            List<Consulta> consultas = new ArrayList<>();
            banco = dbHelper.getReadableDatabase();

            Cursor cursor = banco.rawQuery("SELECT * FROM consultas", null);

            while(cursor.moveToNext()) {

                int id = cursor.getInt(0);
                String nome = cursor.getString(1);
                String telefone = cursor.getString(2);
                String procedimento = cursor.getString(3);
                String data = cursor.getString(4);
                String horario = cursor.getString(5);
                String status = cursor.getString(6);

                Consulta consulta = new Consulta(
                    id, nome, telefone, procedimento, data, horario, status
                );

                consultas.add(consulta);
            }
            cursor.close();

            return consultas;
        }

    /** Busca uma consulta pelo seu identificador. */
    public Consulta buscarPorId(int id) {

        banco = dbHelper.getReadableDatabase();

        Cursor cursor = banco.rawQuery(
                "SELECT * FROM consultas WHERE id = ?",
                new String[]{String.valueOf(id)}
        );

        if (cursor.moveToFirst()) {
            String nome = cursor.getString(1);
            String telefone = cursor.getString(2);
            String procedimento = cursor.getString(3);
            String data = cursor.getString(4);
            String horario = cursor.getString(5);
            String status = cursor.getString(6);

            Consulta consulta = new Consulta(
                    id, nome, telefone, procedimento,
                    data, horario, status
            );
            cursor.close();
            return consulta;
        }
        cursor.close();
        return null;
    }

    /** Atualiza os dados de uma consulta existente. */
    public int atualizar(Consulta consulta) {
            ContentValues valores = new ContentValues();

            valores.put("nome_paciente", consulta.getNomePaciente());
            valores.put("telefone", consulta.getTelefone());
            valores.put("procedimento", consulta.getProcedimento());
            valores.put("data", consulta.getData());
            valores.put("horario", consulta.getHorario());
            valores.put("status", consulta.getStatus());

            banco = dbHelper.getWritableDatabase();

            int resultado = banco.update(
                    "consultas",
                    valores,
                    "id = ?",
                    new String[]{String.valueOf(consulta.getId())}
            );
            return  resultado;
        }

    /** Exclui uma consulta pelo seu identificador. */
    public int excluir(int id){
            banco = dbHelper.getWritableDatabase();

            int resultado = banco.delete(
                    "consultas",
                    "id = ?",
                    new String[]{String.valueOf(id)}
            );
            return resultado;
        }
    }


