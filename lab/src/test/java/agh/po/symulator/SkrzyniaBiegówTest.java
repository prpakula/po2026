package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SkrzyniaBiegówTest {

    @Test
    public void testZmianaBieguWGoreIWDol() {
        Sprzęgło sprzeglo = new Sprzęgło("Sprzeglo", 6.0, 500.0);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("5-biegowa", 40.0, 2000.0, 5, sprzeglo);

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg(); // 1
        skrzynia.zwiekszBieg(); // 2
        assertEquals(2, skrzynia.getAktBieg());
        assertEquals(1.0, skrzynia.getAktPrzelozenie(), 0.001);

        skrzynia.zmniejszBieg(); // 1
        assertEquals(1, skrzynia.getAktBieg());
    }

    @Test
    public void testZakresBiegow() {
        Sprzęgło sprzeglo = new Sprzęgło("Sprzeglo", 6.0, 500.0);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("3-biegowa", 35.0, 1500.0, 3, sprzeglo);

        sprzeglo.wcisnij();
        // Próba zejścia poniżej luzu
        skrzynia.zmniejszBieg();
        assertEquals(0, skrzynia.getAktBieg());

        // Próba wrzucenia ponad 3. bieg
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        skrzynia.zwiekszBieg();
        assertEquals(3, skrzynia.getAktBieg());
    }

    @Test(expected = IllegalStateException.class)
    public void testZwiekszBiegBezSprzegla() {
        Sprzęgło sprzeglo = new Sprzęgło("Sprzeglo", 6.0, 500.0);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("5-biegowa", 40.0, 2000.0, 5, sprzeglo);

        skrzynia.zwiekszBieg(); // sprzęgło puszczone -> ma polecieć wyjątek
    }

    @Test(expected = IllegalStateException.class)
    public void testZmniejszBiegBezSprzegla() {
        Sprzęgło sprzeglo = new Sprzęgło("Sprzeglo", 6.0, 500.0);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("5-biegowa", 40.0, 2000.0, 5, sprzeglo);

        // Najpierw wrzucamy 1. bieg legalnie, potem puszczamy sprzęgło i próbujemy zredukować
        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();
        sprzeglo.zwolnij();

        skrzynia.zmniejszBieg(); // ma polecieć wyjątek
    }
}