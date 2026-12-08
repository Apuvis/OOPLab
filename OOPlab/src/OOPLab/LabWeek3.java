package OOPLab;

class Account
{
    private String name;
    private double balance;
    
    
    public Account(String name, double balance)
    {
        this.name = name;
        this.balance = balance;
    }
    
    public void deposit(double depositAmount)
    {
        if (depositAmount>0)
            balance = balance + depositAmount;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    public String getName() //burada da String tanımladık
    {
        return this.name;
    }
    public double getBalance() //burada double tanımladık balance double olduğu için
    {
        return this.balance;
    }
}

public class LabWeek3 {
    public static void main(String[] args) 
    {                                           
        Account acc1 = new Account("Demir", 444444);
        System.out.println("Name:"+acc1.getName()+"Balance"+acc1.getBalance());
        
        acc1.deposit(50000);
        System.out.println("Balance after deposit:"+ acc1.getBalance());
    }
}
