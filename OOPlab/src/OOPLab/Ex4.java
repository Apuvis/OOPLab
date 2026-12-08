package OOPLab;


enum CompanyName
    {
        APPLE,
        MICROSOFT, 
        GOOGLE, 
        IBM, 
        AKINSOFT
    }


class Employee
{
    private int id;
    private String name;
    
    public Employee(int id, String name)
    {
        this.id=id;
        this.name=name;
                                            
    }
    public String getName()
    {   
        return name;
    }
    public int getId()
    {
        return id;
    }
}

class Company
{
    private Employee employee;
    private CompanyName companyName;
    
    public Company(Employee e, CompanyName c)
    {
        this.employee = e;  
        this.companyName = c;        
    }
    public Employee getEmployee()
    {
        return employee;
    }
    public CompanyName getCompanyName()
    {
        return companyName;
    }
        
}

public class Ex4 {
    public static void main(String[] args)
    {
        Employee emp = new Employee(101, "Ahmet");
        Company comp = new Company(emp, CompanyName.GOOGLE);
                                                                                    
        System.out.println("Calisan adi"+ comp.getEmployee().getName());   
        System.out.println("Sirket"+ comp.getCompanyName());
        
    }
}
