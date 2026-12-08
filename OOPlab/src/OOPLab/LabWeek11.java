package OOPLab;
import java.util.ArrayList;
import java.util.Collections;

class BankAccount implements Comparable<BankAccount> {
    int accountNo;
    String holderName;
    double balance;
    
    public BankAccount(int acc, String holder, double balance){
        this.accountNo = acc;
        this.holderName = holder;
        this.balance = balance;
    }
    
    public void balanceChange(double amount){
        balance = balance - amount;
    }
    
    @Override
    public int compareTo(BankAccount other){
        return this.holderName.compareTo(other.holderName);
    }
    
    @Override
    public String toString(){
        return accountNo + " - " + holderName + " - " + balance;
    }
}


public class LabWeek11 {
    public static void main(String [] args){
        
        BankAccount a1 = new BankAccount(1, "Ahmet", 500);
        BankAccount a2 = new BankAccount(2, "Zeynep", 1500);
        BankAccount a3 = new BankAccount(3, "Can", 800);
        BankAccount a4 = new BankAccount(4, "Burak", 2000);

        ArrayList<BankAccount> myAccounts = new ArrayList<>();
        myAccounts.add(a1);
        myAccounts.add(a2);
        myAccounts.add(a3);
        myAccounts.add(a4);
        
        Collections.sort(myAccounts);
        
        for (BankAccount acc : myAccounts) {
            acc.balanceChange(500);
            System.out.println(acc);
        }
    }
}