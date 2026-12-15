package com.example.odontoplan.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "odontoplan.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    private static final String TABLE_CONSULTAS = "consultas";

    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOME = "nome_paciente";
    private static final String COLUMN_TELEFONE = "telefone";
    private static final String COLUMN_PROCEDIMENTO = "procedimento";
    private static final String COLUMN_DATA = "data";
    private static final String COLUMN_HORARIO = "horario";
    private static final String COLUMN_STATUS = "status";

    @Override
    public void onCreate(SQLiteDatabase db) {

        String sql = "CREATE TABLE " + TABLE_CONSULTAS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_NOME + " TEXT NOT NULL, " +
                COLUMN_TELEFONE + " TEXT NOT NULL, " +
                COLUMN_PROCEDIMENTO + " TEXT NOT NULL, " +
                COLUMN_DATA + " TEXT NOT NULL, " +
                COLUMN_HORARIO + " TEXT NOT NULL, " +
                COLUMN_STATUS + " TEXT NOT NULL" +
                ")";

        db.execSQL(sql);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){

    }
}

