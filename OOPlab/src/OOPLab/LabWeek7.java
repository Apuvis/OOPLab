package OOPLab;
import java.util.Date;
import java.util.ArrayList;

class Document{
    private String[] authors;
    private Date date;
    private String name;
    
    public String[] getAuthor(){
       
        return authors;
    }
    public void addAuthor(String name){
        
    }
    
    public Date getDate()
    {
        return date;
    }
}

class Book extends Document{
    private String title;
    
    
    public String getTitle(){
        return title;
    }        
    
}

class EMail extends Document{
    private String subject;
    private String[] to;
    
    public String getSubject(){
        return subject;
    }
    public String[] getTo(){
        return to;
    }
}



public class LabWeek7 {
    public static void main(String[] args){
             
        
    }
}
