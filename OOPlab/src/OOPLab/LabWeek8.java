package OOPLab;

class Person{
    protected String name;
    protected int age;
    
    
    public Person(String name, int age)
    {
        this.name = name;
        this.age = age;
    }
    
    public void introduce()
    {
        System.out.println("I am" + name + "," + age);
    }
    
}

class Student extends Person{
    
    protected int studentId;
                                                            
    
    public Student(String name, int age, int studentId)
    {
        super(name, age);
        this.studentId = studentId;
    }
    
    @Override
    public void introduce()
    {
        super.introduce();
        System.out.println("Student ID:" + studentId);
        
    }
}       

class Teacher extends Person{
    
    String branch;
                                                            
    
    public Teacher(String name, int age, String branch)
    {
        super(name, age);
        this.branch = branch;
    }
    
    @Override
    public void introduce()
    {
        super.introduce();
        System.out.println("Branch" + branch);
        
    }
}     


public class LabWeek8 {
    public static void main(String[] args){
        
        Teacher t1 = new Teacher("Eray", 25, "Dif Equations");
        Student s1 = new Student("Omar", 20, 36363636);
        Student s2 = new Student("Sencer", 19, 11111111);
        
        Person[] schoolpeople = {t1, s1, s2};
        
        for(Person p : schoolpeople)
        {
            p.introduce();
        }
        
        
    }
}
