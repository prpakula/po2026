package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class PozycjaTest {

    @Test
    public void testPrzemiescDodatnie() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(3, 4); // odległość = 5

        p.przemiesc(1.0, 2.5, cel); // połowa drogi
        assertEquals(1.5, p.getX(), 0.001);
        assertEquals(2.0, p.getY(), 0.001);
    }

    @Test
    public void testPrzemiescUjemne() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(-3, -4);

        p.przemiesc(1.0, 2.5, cel);
        assertEquals(-1.5, p.getX(), 0.001);
        assertEquals(-2.0, p.getY(), 0.001);
    }

    @Test
    public void testPrzemiescZeroINull() {
        Pozycja p = new Pozycja(2, 2);

        p.przemiesc(1.0, 5.0, null);
        assertEquals(2.0, p.getX(), 0.001);
        assertEquals(2.0, p.getY(), 0.001);

        p.przemiesc(1.0, 0.0, new Pozycja(10, 10));
        assertEquals(2.0, p.getX(), 0.001);
        assertEquals(2.0, p.getY(), 0.001);
    }

    @Test
    public void testNiePrzestrzeliCelu() {
        Pozycja p = new Pozycja(0, 0);
        Pozycja cel = new Pozycja(5, 5);

        p.przemiesc(10.0, 10.0, cel);
        assertEquals(5.0, p.getX(), 0.001);
        assertEquals(5.0, p.getY(), 0.001);
    }
}