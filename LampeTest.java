
import org.junit.Test;
public class LampeTest
{
    
    @Test 
       public void test_printLampe()
    
    {
        Lampe Weiss ;
        Lampe Schwarz ;
         
        Weiss = new Lampe("Weiss" , 20 , true );
        Schwarz = new Lampe("Schwarz" , 15 , false );
        
        Weiss.printLampe();
        Schwarz.printLampe();
        
    }
    

}