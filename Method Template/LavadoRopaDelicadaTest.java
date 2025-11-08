package service;

import org.junit.Before;
import org.junit.Test;

import java.io.ByteArrayOutputStream;

import static org.junit.Assert.*;

public class LavadoRopaDelicadaTest {

    private LavadoRopaDelicada lavado;
    private ByteArrayOutputStream out;

    @Before
    public void before() throws Exception {
        lavado = new LavadoRopaDelicada();
        out = new ByteArrayOutputStream();
        System.setOut(new java.io.PrintStream(out));
    }

    @Test
    public void testPrepararRopa() {
        lavado.prepararRopa();
        assertTrue(out.toString().toLowerCase().contains("seleccionando"));
    }

    @Test
    public void testAgregarDetergente() {
        lavado.agregarDetergente();
        assertTrue(out.toString().toLowerCase().contains("jabón"));
    }

    @Test
    public void testLavarEnAgua() {
        lavado.lavarEnAgua();
        assertTrue(out.toString().toLowerCase().contains("lavando"));
    }

    @Test
    public void testSecar() {
        lavado.secar();
        assertTrue(out.toString().toLowerCase().contains("secando"));
    }

    @Test
    public void testGuardar() {
        lavado.guardar();
        assertTrue(out.toString().toLowerCase().contains("guardando"));
    }

    @Test
    public void testToString() {
        String esperado = "lavadoropadelicada{tiporopa='null'}";
        String obtenido = lavado.toString().toLowerCase();
        assertEquals(esperado, obtenido);
    }
}