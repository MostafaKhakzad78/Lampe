public class Lampe
{
    private String  farbe;
    private int     watt;
    private boolean dimmbar;

    public Lampe(String neuFarbe, int neuWatt, boolean neuDimmbar)
    {
        setFarbe(neuFarbe);
        setDimmbar(neuDimmbar);
        setWatt(neuWatt);
    }

    public Lampe(String neuFarbe, int neuWatt)
    {
        setFarbe(neuFarbe);
        setDimmbar(false);
        setWatt(neuWatt);
    }

    public Lampe(String neuFarbe)
    {
        setFarbe(neuFarbe);
        setDimmbar(false);
        setWatt(5);
    }

    public Lampe()
    {
        setFarbe("UNKN");
        setDimmbar(false);
        setWatt(5);
    }

    public void setFarbe(String farbe)
    {
        this.farbe = farbe;
    }

    public void setWatt(int watt)
    {
        if (dimmbar == true)
        {
            if ((watt >= 1) && (watt <= 100))
            {
                this.watt = watt;
            }
            else
            {
                if (watt < 1)
                {
                    System.out.println("Fehler: min 1 Watt!");
                    this.watt = 1;
                }
                else
                {
                    System.out.println("Fehler: max 100 Watt!");
                    this.watt = 100;
                }
            }
        }
        else
        {
            if ((watt >= 5) && (watt <= 500))
            {
                this.watt = watt;
            }
            else
            {
                if (watt < 5)
                {
                    System.out.println("Fehler: min 5 Watt!");
                    this.watt = 5;
                }
                else
                {
                    System.out.println("Fehler: max 500 Watt!");
                    this.watt = 500;
                }
            }
        }
    }

    public void setDimmbar(boolean dimmbar)
    {
        this.dimmbar = dimmbar;
    }

    public String getFarbe()
    {
        return farbe;
    }

    public int getWatt()
    {
        return watt;
    }

    public boolean getDimmbar()
    {
        return dimmbar;
    }

    public String getOrt()
    {
        int pos;

        if (farbe.contains(" ") == true)
        {
            pos = farbe.indexOf(' ');
            return farbe.substring(0, pos);
        }
        else
        {
            System.out.println("Fehler: kein Ort!");
            return null;
        }
    }

    public String getLampenFarbe()
    {
        int pos;

        pos = farbe.indexOf(' ')+1;
        return farbe.substring(pos);
    }

    public void printLampe()
    {
        if (dimmbar == true)
        {
            System.out.println(farbe + " Lampe: " + watt + " Watt - dimmbar");
        }
        else
        {
            System.out.println(farbe + " Lampe: " + watt + " Watt - nicht dimmbar");
        }
    }
}
  
    
    
    
    
    
    
    
