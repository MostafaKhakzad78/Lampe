public class TestObjectReference
{
    public void testen()
    {
        Lampe a, b, c, d, e;

        b = new Lampe("Rot", 8, false);
        c = new Lampe("Weiss", 12, false);
        a = b;
        a.setWatt(10);
        d = new Lampe("Grau", 40, true);
        e = c;

        b = d;
        b.setWatt(35);
        c.setDimmbar(true);
        e.setFarbe("Blau");

        d = a;
        d.setFarbe("Schwarz");
        d.setDimmbar(true);
        a = new Lampe("Gelb", 6, false);
        a.setWatt(9);

        c = b;
        c.setFarbe("Gruen");
        e.setWatt(15);
        b.setDimmbar(false);

        d = e;
        d.setWatt(18);
        e = new Lampe("Braun", 25, true);
        e.setFarbe("Violett");

        System.out.println(a);
        a.printLampe();
        System.out.println(b);
        b.printLampe();
        System.out.println(c);
        c.printLampe();
        System.out.println(d);
        d.printLampe();
        System.out.println(e);
        e.printLampe();
    }
}