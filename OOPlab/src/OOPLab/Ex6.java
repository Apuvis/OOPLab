package OOPLab;

//Week 6 quiz question

class Patient
{
    private int patientId;
    private String name;
    private static int counter = 1;
    
    public Patient(String name)
    {                               
        this.patientId=counter++;
        this.name=name;
    }
    public String getName(String name)
    {
        return name;
    }
    public int getPatientId(int id)
    {
        return counter;
    }
    
    @Override
    public String toString() {
        return "Patient ID: " + patientId + " | Name: " + name;
    }
    
}


public class Ex6 //hospital class
{
    public static Patient[] patients;
    
    public static void main(String[] args) 
    {                                           
        patients = new Patient[4];
        patients[0] = new Patient("Omar");
        patients[1] = new Patient("Eray");
        patients[2] = new Patient("Panky");
        patients[3] = new Patient("Zeitnot");
        
        for(int i = 0; i<patients.length; i++)
        {
            System.out.println(patients[i]);
        }
    }
}
