package com.exemplo;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    @Test
    public void testSaudacao() {
        App app = new App();
        String resultado = app.saudacao("João");
        assertEquals("Olá, João! Bem-vindo ao Maven!", resultado);
    }

    @Test
    public void testSaudacaoMundo() {
        App app = new App();
        String resultado = app.saudacao("Mundo");
        assertTrue(resultado.contains("Mundo"));
    }
}
