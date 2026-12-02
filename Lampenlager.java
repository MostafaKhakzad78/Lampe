public class Lampenlager
{
    private String name;
    private Lampe lampe0;
    private Lampe lampe1;
    private Lampe lampe2;

    public Lampenlager()
    {
        setName("SuperLampenlager");
    }

    public Lampenlager(String name)
    {
        setName(name);
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void hinzufugen(Lampe neu)
    {
        if (lampe0 == null)
        {
            lampe0 = neu;
        }
        else
        {
            if (lampe1 == null)
            {
                lampe1 = neu;
            }
            else
            {
                if (lampe2 == null)
                {
                    lampe2 = neu;
                }
                else
                {
                    System.out.println("Lampenlager ist voll!");
                }
            }
        }
    }

    public void printLampenlager()
    {
        System.out.println(name);
        if (lampe0 != null)
        {
            lampe0.printLampe();
        }
        if (lampe1 != null)
        {
            lampe1.printLampe();
        }
        if (lampe2 != null)
        {
            lampe2.printLampe();
        }
    }

    public int anzLampe()
    {
        int anz;
        anz = 0;
        if (lampe0 != null)
        {
            anz++;
        }
        if (lampe1 != null)
        {
            anz++;
        }
        if (lampe2 != null)
        {
            anz++;
        }
        return anz;
    }

    public int anzDimmbar()
    {
        int anz;
        anz = 0;
        if (lampe0 != null)
        {
            if (lampe0.getDimmbar() == true)
            {
                anz++;
            }
        }
        if (lampe1 != null)
        {
            if (lampe1.getDimmbar() == true)
            {
                anz++;
            }
        }
        if (lampe2 != null)
        {
            if (lampe2.getDimmbar() == true)
            {
                anz++;
            }
        }
        return anz;
    }

    public int minWatt()
    {
        int min;
        min = 999999;
        if (lampe0 != null)
        {
            if (lampe0.getWatt() < min)
            {
                min = lampe0.getWatt();
            }
        }
        if (lampe1 != null)
        {
            if (lampe1.getWatt() < min)
            {
                min = lampe1.getWatt();
            }
        }
        if (lampe2 != null)
        {
            if (lampe2.getWatt() < min)
            {
                min = lampe2.getWatt();
            }
        }
        return min;
    }

    public int maxWatt()
    {
        int max;
        max = -9999;
        if (lampe0 != null)
        {
            if (lampe0.getWatt() > max)
            {
                max = lampe0.getWatt();
            }
        }
        if (lampe1 != null)
        {
            if (lampe1.getWatt() > max)
            {
                max = lampe1.getWatt();
            }
        }
        if (lampe2 != null)
        {
            if (lampe2.getWatt() > max)
            {
                max = lampe2.getWatt();
            }
        }
        return max;
    }

    public int maxWattNichtDimmbar()
    {
        int max;
        max = -9999;
        if (lampe0 != null)
        {
            if ((lampe0.getDimmbar() == false) && (lampe0.getWatt() > max))
            {
                max = lampe0.getWatt();
            }
        }
        if (lampe1 != null)
        {
            if ((lampe1.getDimmbar() == false) && (lampe1.getWatt() > max))
            {
                max = lampe1.getWatt();
            }
        }
        if (lampe2 != null)
        {
            if ((lampe2.getDimmbar() == false) && (lampe2.getWatt() > max))
            {
                max = lampe2.getWatt();
            }
        }
        return max;
    }

    public double avgWatt()
    {
        double sum;
        int anz;

        sum = 0;
        anz = 0;
        if (lampe0 != null)
        {
            sum = sum + lampe0.getWatt();
            anz++;
        }
        if (lampe1 != null)
        {
            sum = sum + lampe1.getWatt();
            anz++;
        }
        if (lampe2 != null)
        {
            sum = sum + lampe2.getWatt();
            anz++;
        }
        if (anz > 0)
        {
            return sum/anz;
        }
        else
        {
            System.out.println("Fehler: keine passende Lampe!");
            return -999;
        }
    }

  public int avgWattNichtDimmbar()
 {
    return 0;
 }

}