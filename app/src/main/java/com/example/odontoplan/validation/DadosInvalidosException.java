package com.example.odontoplan.validation;

/** Representa erros de validação dos dados. */
public class DadosInvalidosException extends Exception{

    /** Cria uma exceção com a mensagem informada. */
    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
