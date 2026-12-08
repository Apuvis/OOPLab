package OOPLab;
import java.util.Scanner;

class Employee2
{
    String name;
    int socialSecurityNumber;
    float wage;
    int workingHours;
    
    public void displayInfo()
    {
        System.out.println("Isim:"+ name);
        System.out.println("SocialSecNumber:" + socialSecurityNumber);
        System.out.println("Working Hours"+ workingHours);
    }
    
    public void displaySalary()
    {
        System.out.println("Salary:" + (wage*workingHours*30));
    }
}

public class LabWeek2 {


    public static void main(String[] args) 
    {
    Employee2 emp1 = new Employee2();
    emp1.name = "Omar";
    emp1.socialSecurityNumber = 3636;
    emp1.wage = 10.5f;   //10.5f yazmamızın sebebi javanın 10.5 i double kabul etmesi. Float kabul etmesi için f yaz  
    emp1.workingHours = 7;
    
    emp1.displayInfo();
    emp1.displaySalary();
    
    Scanner calisaninput = new Scanner(System.in);
    Employee2 emp2 = new Employee2();
    
    System.out.print("Isim giriniz");
    emp2.name = calisaninput.nextLine();
    
    System.out.print("Sosyal guvenlik numarasi giriniz");
    emp2.socialSecurityNumber = calisaninput.nextInt(); //aldığımız verinin türünü next kısmında belirtiyoruz.
    
    System.out.print("Saatlik ucretinizi soyleyiniz");
    emp2.wage = calisaninput.nextFloat();
    
    System.out.print("Kac saat calisiyorsunuz");
    emp2.workingHours = calisaninput.nextInt();
    
    
    emp2.displayInfo();
    emp2.displaySalary();
    
    
    }
    
}



