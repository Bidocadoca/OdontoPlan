package com.example.odontoplan.model;

public class Consulta {

    private int id;
    private String nomePaciente;
    private String telefone;
    private String procedimento;
    private String data;
    private String horario;
    private String status;



    public Consulta(int id, String nomePaciente, String telefone, String procedimento, String data, String horario, String status) {
        this.id = id;
        this.nomePaciente = nomePaciente;
        this.telefone = telefone;
        this.procedimento = procedimento;
        this.data = data;
        this.horario = horario;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getProcedimento() {
        return procedimento;
    }

    public void setProcedimento(String procedimento) {
        this.procedimento = procedimento;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

