package OOPLab;

class Person
{
    static int idCounter = 1;
    
    int id;
    String firstName;
    String lastName;
    int age;
    
    Person(int id, String firstName, String lastName, int age)
    {           
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.age=age;
    }
    
    Person(String firstName, String lastName)
    {
        this(idCounter++, firstName, lastName, 0);
        
    }             
    
    Person(int id)
    {
        this(id , null, null, 0);
        
    }
    Person() {
        this(idCounter++, null, null, 0);
    }
     
}

public class LabWeek6 {
    public static void main(String[] args) 
    {                                       
        Person p1 = new Person("Ata", "Deniz"); //2. constructor çalışacak
        Person p2 = new Person();               //4. constructor çalışacak
    }
}

//kodun çalışma mantığı giriş ekranında hangi değeri girdiysen onların değer alması ve işin sonunda id nin artması

