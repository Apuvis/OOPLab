package OOPLab;


interface Payable{
    double getPaymentAmount();
}


class Invoice implements Payable{
    private String partNumber;
    private int quantity;
    private double pricePerItem;
    
    public Invoice(String partNumber, int quantity, double pricePerItem){
        this.partNumber=partNumber;         
        this.quantity=quantity;
        this.pricePerItem=pricePerItem;
    }
    
    @Override
    public double getPaymentAmount(){ //defined it as public bcs we overrided it from interface so it must be public
        return quantity*pricePerItem;   
    }
    @Override
    public String toString(){
        return String.format("partNumber:"+ partNumber + "quantity" + quantity + "Prcperitem" + pricePerItem);
    }
    
}

class Employee implements Payable{
    private int salary;
    private String name;
    
    public Employee(int salary, String name){
        this.name=name;
        this.salary=salary;
    }
    
    public double earning(){
        return salary;
    }
    
    @Override
    public double getPaymentAmount(){
        return earning();
    }
    @Override
    public String toString(){
        return String.format("Employee:"+ name + "Salary:"+ earning());
    }

}                       


public class LabWeek10 {
    public static void main(String[] args){
        Payable[] payables = {
            new Invoice("143", 5, 400),
            new Invoice("144", 4, 300),
            new Employee(300, "John Doe"),
            new Employee(500, "Jane Doe"),
        };
        
        for (Payable p: payables){
            System.out.println(p);
            System.out.println("Payment:" + p.getPaymentAmount());
        }
    }
}
