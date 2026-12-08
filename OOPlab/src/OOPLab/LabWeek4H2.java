package OOPLab;

class Workers
{
    
    String name;
    int salary;
    static int counter = 0;
    
    public Workers()
    {
        counter++;
    }
    
    public void setSalary(int salary)
    {
        if (salary < 0) 
        {
        throw new IllegalArgumentException("salary amount must be greater than zero");
        }
        this.salary = salary;
    }
    public void setName(String name)
    {           
        this.name = name;            
    }
    
      
}

public class LabWeek4H2
{
    public static void main(String[] args) 
    {                                           
    Workers worker1 = new Workers();
    Workers worker2 = new Workers();
    Workers worker3 = new Workers();
    
    try
    {
        worker1.setSalary(-500);
    }
    catch (Exception e)
    {
    System.out.println(e.getMessage());
    }
    finally
    {
    System.out.println("Bitti");
    }
    System.out.println("Toplam isci sayisi: " + Workers.counter);
    }
        
}
