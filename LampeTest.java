import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LampeTest
{
    @Test
    public void test_setWattNichtDimmbar_501()
    {
        Lampe lampe;

        lampe = new Lampe("Weiss", 501, false);
        assertEquals(500, lampe.getWatt());
    }

    @Test
    public void test_setWattNichtDimmbar_250()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 250, false);
        assertEquals(250, lampe.getWatt());
    }

    @Test
    public void test_setWattNichtDimmbar_4()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 4, false);
        assertEquals(5, lampe.getWatt());
    }

    @Test
    public void test_setWattNichtDimmbar_5()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 5, false);
        assertEquals(5, lampe.getWatt());
    }

    @Test
    public void test_setWattNichtDimmbar_500()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 500, false);
        assertEquals(500, lampe.getWatt());
    }

    @Test
    public void test_setWattDimmbar_101()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 101, true);
        assertEquals(100, lampe.getWatt());
    }

    @Test
    public void test_setWattDimmbar_50()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, true);
        assertEquals(50, lampe.getWatt());
    }

    @Test
    public void test_setWattDimmbar_0()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 0, true);
        assertEquals(1, lampe.getWatt());
    }

    @Test
    public void test_setWattDimmbar_1()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 1, true);
        assertEquals(1, lampe.getWatt());
    }

    @Test
    public void test_setWattDimmbar_100()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 100, true);
        assertEquals(100, lampe.getWatt());
    }

    @Test
    public void test_dimmbar_false()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        assertEquals(false, lampe.getDimmbar());
    }

    @Test
    public void test_dimmbar_true()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        lampe.setDimmbar(true);
        assertEquals(true, lampe.getDimmbar());
    }

    @Test
    public void test_setFarbe()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        lampe.setFarbe("Rot");
        assertEquals("Rot", lampe.getFarbe());
    }

    @Test
    public void test_getOrt_OK()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        lampe.setFarbe("Zimmer Weiss");
        assertEquals("Zimmer", lampe.getOrt());
    }

    @Test
    public void test_getOrt_Fehler()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        assertEquals(null, lampe.getOrt());
    }

    @Test
    public void test_getLampenFarbe_OK()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        lampe.setFarbe("Zimmer Weiss");
        assertEquals("Weiss", lampe.getLampenFarbe());
    }

    @Test
    public void test_getLampenFarbe_Falsch()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        assertEquals("Weiss", lampe.getLampenFarbe());
    }

    @Test
    public void test_printLampe()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        lampe.printLampe();
        lampe.setDimmbar(true);
        lampe.printLampe();
    }

    @Test
    public void test_setWatt()
    {
        Lampe lampe;
        lampe = new Lampe("Weiss", 50, false);
        lampe.setWatt(501);
        assertEquals(500, lampe.getWatt());
    }



}