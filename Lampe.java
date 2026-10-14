
public class Lampe
{
    private String Farbe = "UNKN";
    private int Watt = 0;
    private boolean Dimmbar = false;
    
    public String getFarbe() {
        return Farbe;
    }
    
    public int getWatt() {
        return Watt;
    }
    public boolean getDimmbar() {
        return Dimmbar;
    }
    
    public void setFarbe(String neuFarbe ) {
        this.Farbe = neuFarbe;
    }
    
    public void setWatt(int neuWatt) {
        this.Watt = neuWatt;
    }
    public void setDimmbar(boolean neuDimmbar) {
        this.Dimmbar = neuDimmbar;
    }
    
    
    public Lampe(String farbe, int watt, boolean dimmbar){
        setFarbe(farbe);
        setWatt(watt);
        setDimmbar(dimmbar);
    }
    
        public void printLampe()
    
    {
        if(Dimmbar == true)
        {
            System.out.println(Farbe + " Lampe " + ":" + Watt + " watt " + " - " + Dimmbar );
            
        }else {
            System.out.println(Farbe + " Lampe " + ":" + Watt + " watt ");
        }
        
    }
    
    
    
    
    
    
    
    
    
}