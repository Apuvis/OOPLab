package OOPLab;

class Account
{
    String name;
    double balance;
    
    Account()
    {
        name = "Bahadur";
        balance = 123456;
    }
    
    Account(String name, double balance)
    {
        this.name = name;
        this.balance = balance;
    }
    
}

public class Ex2 {
    public static void main(String[] args) 
    {                                       
        Account acc1 = new Account();
        System.out.println("Name:"+acc1.name+"Balance:"+acc1.balance);
        
        Account acc2 = new Account("Demir", 444444);
        System.out.println("Overloaded constructor name:"+acc2.name+"Balance"+acc2.balance);
        
    }
}
