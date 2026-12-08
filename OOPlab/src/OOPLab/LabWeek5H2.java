package OOPLab;

enum Branch{
    MATH,
    PHYSICS,
    CS,
    ENG
}

//BURADAKİ EN ÖNEMLİ ŞEYLERDEN BİRİSİ ENUM BRANCH OLARAK OLUŞTURDUĞUMUZ ŞEYİN
//ASLINDA BİR DEĞİŞKEN OLDUĞUNU UNUTMAMAMIZ LAZIM YANİ ARTIK O BİR VERİ TİPİ.
//TIPKI İNT GİBİ STRİNG GİBİ FLOAT GİBİ.


class Teacher
{
    int id;
    private Branch branch;
    
    public Teacher(int id, Branch branch)
    {
        this.id = id;
        this.branch = branch;
    }   
    
    public Branch    getBranch()
    {
        return branch;
        
    }
}
                
public class LabWeek5H2 
{
    public static void main(String[] args) 
    {                                           
        Teacher tc1 = new Teacher(1,Branch.MATH);
        Teacher tc2 = new Teacher(2,Branch.PHYSICS);
        Teacher tc3 = new Teacher(3,Branch.CS);
        Teacher tc4 = new Teacher(4,Branch.ENG);
        
        Teacher teachers[] = {tc1, tc2, tc3, tc4};
        
        for(int i = 0; i<4; i++)
        {
            System.out.println("Teacher branch:"+ teachers[i].getBranch());
        }
        
    }
}
