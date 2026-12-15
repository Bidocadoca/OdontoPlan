package com.example.odontoplan.validation;
import com.example.odontoplan.validation.DadosInvalidosException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/** Contém as regras de validação das consultas. */
public class ConsultaValidator {

    /** Valida o nome do paciente. */
    public static void validarNome(String nome) throws DadosInvalidosException {

        if (nome == null || nome.trim().isEmpty()) {
            throw new DadosInvalidosException(
                    "O nome do paciente é obrigatório."
            );
        }

        if (nome.trim().length() < 3) {
            throw new DadosInvalidosException(
                    "O nome do paciente deve ter pelo menos 3 caracteres."
            );
        }

    }

    /** Valida o número de telefone. */
    public static void validarTelefone(String telefone) throws DadosInvalidosException {

        if (telefone == null || !telefone.replaceAll("\\D", "").matches("\\d{10,11}")) {

            throw new DadosInvalidosException(
                    "O telefone deve conter 10 ou 11 números."
            );
        }

    }

    /** Valida o procedimento odontológico. */
   public static void validarProcedimento(String procedimento) throws DadosInvalidosException {

        if (procedimento == null || procedimento.trim().isEmpty()) {

            throw new DadosInvalidosException(
                    "O procedimento é obrigatório."
            );
        }

    }

    /** Valida a data da consulta. */
    public static void validarData(String data) throws DadosInvalidosException {

        if (data == null || data.trim().isEmpty()) {
            throw new DadosInvalidosException(
                    "A data é obrigatória."
            );
        }

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        formato.setLenient(false);
        formato.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));

        try {
            java.text.ParsePosition posicao = new java.text.ParsePosition(0);
            java.util.Date dataConvertida = formato.parse(data, posicao);

            if (dataConvertida == null || posicao.getIndex() != data.length()) {
                throw new DadosInvalidosException(
                        "A data informada é inválida. Use dd/MM/yyyy."
                );
            }

        } catch (Exception e) {
            if (e instanceof DadosInvalidosException) {
                throw (DadosInvalidosException) e;
            }

            throw new DadosInvalidosException(
                    "A data informada é inválida. Use dd/MM/yyyy."
            );
        }
    }

    /** Valida o horário da consulta. */
    public static void validarHorario(String horario) throws DadosInvalidosException {

        if (horario == null || horario.trim().isEmpty()) {
            throw new DadosInvalidosException(
                    "O horário é obrigatório."
            );
        }

        SimpleDateFormat formato = new SimpleDateFormat("HH:mm");
        formato.setLenient(false);

        java.text.ParsePosition posicao = new java.text.ParsePosition(0);
        java.util.Date horarioConvertido = formato.parse(horario, posicao);

        if (horarioConvertido == null || posicao.getIndex() != horario.length()) {
            throw new DadosInvalidosException(
                    "O horário informado é inválido. Use HH:mm."
            );
        }
    }

    /** Valida o status da consulta. */
    public static void validarStatus(String status) throws DadosInvalidosException {

        if (status == null ||
                !(status.equals("Agendado") ||
                        status.equals("Em andamento") ||
                        status.equals("Concluído") ||
                        status.equals("Cancelado"))) {

            throw new DadosInvalidosException(
                    "O status informado é inválido."
            );
        }

    }

    /** Executa todas as validações de uma consulta. */
    public static void validarConsulta(
            String nome, String telefone, String procedimento, String data, String horario, String status
    ) throws DadosInvalidosException {
        validarNome(nome);
        validarTelefone(telefone);
        validarProcedimento(procedimento);
        validarData(data);
        validarHorario(horario);
        validarStatus(status);

    }
}
