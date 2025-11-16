package service;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

import java.io.ByteArrayOutputStream;

public class FlyWithWingsTest {
    private FlyBehavior fb;
    private ByteArrayOutputStream out;
    @org.junit.Before
    public void before() throws Exception {
        fb = new FlyWithWings();
        out = new ByteArrayOutputStream();
        System.setOut( new java.io.PrintStream(out));
    }

    @org.junit.Test
    public void testFly() {
        fb.fly();
        String esperado = "Puedo volar... ";
        String obtenido =  out.toString().toLowerCase().trim();
        assertEquals(esperado , obtenido);
    }

    @org.junit.Test
    public void testToString(){
        String esperado = "";
        String obtenido = fb.toString().toLowerCase();
        assertEquals(esperado, obtenido);
    }
}