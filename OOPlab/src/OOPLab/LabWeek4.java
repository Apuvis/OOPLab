package OOPLab;
import java.util.InputMismatchException;
import java.util.Scanner;


public class LabWeek4 
{
    public static void main(String[] args) 
    {                                           
        int sayi1;

        Scanner sayigir = new Scanner(System.in);   
        
        try 
        {
            sayi1 = sayigir.nextInt();
            System.out.println("Girdiginiz sayi" + sayi1);
        }                               
        catch (InputMismatchException a)
        {System.out.println("Girdiginiz bir sayi degildi. Lutfen tekrar deneyin.");
            
        }
        finally 
        {
            System.out.println("Tamamlandi"); 
        }
        
    }
}



