import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LampenlagerTest
{
    @Test
    public void testAvgWatt()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(-999, max.avgWatt(), 0.0001);
        max.hinzufugen(weiss);
        assertEquals(250, max.avgWatt(), 0.0001);
        max.hinzufugen(rot);
        assertEquals(150, max.avgWatt(), 0.0001);
        max.hinzufugen(blau);
        assertEquals(133.3333, max.avgWatt(), 0.0001);
    }

    @Test
    public void testAnzLampe()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(0, max.anzLampe());
        max.hinzufugen(weiss);
        assertEquals(1, max.anzLampe());
        max.hinzufugen(rot);
        assertEquals(2, max.anzLampe());
        max.hinzufugen(blau);
        assertEquals(3, max.anzLampe());
    }

    @Test
    public void testAnzDimmbar0()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, false);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(0, max.anzDimmbar());
        max.hinzufugen(weiss);
        assertEquals(0, max.anzDimmbar());
        max.hinzufugen(rot);
        assertEquals(0, max.anzDimmbar());
        max.hinzufugen(blau);
        assertEquals(0, max.anzDimmbar());
    }

    @Test
    public void testAnzDimmbar1()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(0, max.anzDimmbar());
        max.hinzufugen(weiss);
        assertEquals(0, max.anzDimmbar());
        max.hinzufugen(rot);
        assertEquals(1, max.anzDimmbar());
        max.hinzufugen(blau);
        assertEquals(1, max.anzDimmbar());
    }

    @Test
    public void testAnzDimmbar2()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, true);
        assertEquals(0, max.anzDimmbar());
        max.hinzufugen(rot);
        assertEquals(1, max.anzDimmbar());
        max.hinzufugen(blau);
        assertEquals(2, max.anzDimmbar());
        max.hinzufugen(weiss);
        assertEquals(2, max.anzDimmbar());
    }

    @Test
    public void testMaxWatt0()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(-9999, max.maxWatt());
        max.hinzufugen(weiss);
        assertEquals(250, max.maxWatt());
        max.hinzufugen(rot);
        assertEquals(250, max.maxWatt());
        max.hinzufugen(blau);
        assertEquals(250, max.maxWatt());
    }

    @Test
    public void testMaxWatt1()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(-9999, max.maxWatt());
        max.hinzufugen(rot);
        assertEquals(50, max.maxWatt());
        max.hinzufugen(weiss);
        assertEquals(250, max.maxWatt());
        max.hinzufugen(blau);
        assertEquals(250, max.maxWatt());
    }

    @Test
    public void testMaxWatt2()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(-9999, max.maxWatt());
        max.hinzufugen(rot);
        assertEquals(50, max.maxWatt());
        max.hinzufugen(blau);
        assertEquals(100, max.maxWatt());
        max.hinzufugen(weiss);
        assertEquals(250, max.maxWatt());
    }

    @Test
    public void testMinWatt()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(999999, max.minWatt());
        max.hinzufugen(weiss);
        assertEquals(250, max.minWatt());
        max.hinzufugen(blau);
        assertEquals(100, max.minWatt());
        max.hinzufugen(rot);
        assertEquals(50, max.minWatt());
    }

    @Test
    public void testMaxWattNichtDimmbar()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(-9999, max.maxWattNichtDimmbar());
        max.hinzufugen(rot);
        assertEquals(-9999, max.maxWattNichtDimmbar());
        max.hinzufugen(blau);
        assertEquals(100, max.maxWattNichtDimmbar());
        max.hinzufugen(weiss);
        assertEquals(250, max.maxWattNichtDimmbar());
    }
    
    @Test
    public void testLagerVoll()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        assertEquals(0, max.anzLampe());
        max.hinzufugen(weiss);
        assertEquals(1, max.anzLampe());
        max.hinzufugen(rot);
        assertEquals(2, max.anzLampe());
        max.hinzufugen(blau);
        assertEquals(3, max.anzLampe());
        max.hinzufugen(weiss);
        assertEquals(3, max.anzLampe());
    }

    @Test
    public void testPrintLampenlager()
    {
        Lampenlager max;
        Lampe weiss, rot, blau;

        max = new Lampenlager("Die MAX Lager!");
        weiss = new Lampe("Weiss", 250, false);
        rot   = new Lampe("Rot",    50, true);
        blau  = new Lampe("Blau",  100, false);
        max.hinzufugen(weiss);
        max.hinzufugen(rot);
        max.hinzufugen(blau);
        max.printLampenlager();
    }

}

