
package com.example.odontoplan;

import org.junit.Test;

import static org.junit.Assert.assertThrows;

import com.example.odontoplan.validation.ConsultaValidator;
import com.example.odontoplan.validation.DadosInvalidosException;

public class ConsultaValidatorTest {

    @Test
    public void nomeInvalidoDeveLancarExcecao() {
        assertThrows(DadosInvalidosException.class, () ->
                ConsultaValidator.validarNome("Jo")
        );
    }

    @Test
    public void telefoneInvalidoDeveLancarExcecao() {
        assertThrows(DadosInvalidosException.class, () ->
                ConsultaValidator.validarTelefone("12345")
        );
    }

    @Test
    public void dataInvalidaDeveLancarExcecao() {
        assertThrows(DadosInvalidosException.class, () ->
                ConsultaValidator.validarData("31/02/2026")
        );
    }
}
