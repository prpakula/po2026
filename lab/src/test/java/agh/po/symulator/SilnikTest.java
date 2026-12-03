package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.*;

public class SilnikTest {

    @Test
    public void testStartIStop() {
        Silnik s = new Silnik("2.0 TDI", 140.0, 6000.0, 5000);
        assertEquals(0, s.getObroty());

        s.uruchom();
        assertEquals(800, s.getObroty());

        s.zatrzymaj();
        assertEquals(0, s.getObroty());
    }

    @Test
    public void testZwiekszanieIZmniejszanieObrotow() {
        Silnik s = new Silnik("2.0 TDI", 140.0, 6000.0, 5000);
        s.uruchom(); // 800

        s.zwiekszObroty(); // 1300
        s.zwiekszObroty(); // 1800
        assertEquals(1800, s.getObroty());

        s.zmniejszObroty(); // 1300
        assertEquals(1300, s.getObroty());
    }

    @Test
    public void testLimitMaxObrotow() {
        Silnik s = new Silnik("1.2", 90.0, 3000.0, 1500);
        s.uruchom();       // 800
        s.zwiekszObroty(); // 1300
        s.zwiekszObroty(); // 1800 > 1500 -> powinno zostać 1300

        assertEquals(1300, s.getObroty());
    }

    @Test
    public void testZgaszonySilnikNieWchodziNaObroty() {
        Silnik s = new Silnik("1.2", 90.0, 3000.0, 5000);
        s.zwiekszObroty();
        assertEquals(0, s.getObroty());
    }
}