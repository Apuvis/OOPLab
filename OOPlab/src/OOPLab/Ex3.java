package OOPLab;

class Time1
{
     private int hour;   
     private int minute;
     private int second;
     
     public Time1(int hour, int minute, int second)
     {
         setHour(hour);
         setMinute(minute);
         setSecond(second);      
     }
     
     public void setHour(int hour)
     {
         if (hour<0 || hour>=23)
             throw new IllegalArgumentException("Hour must be 0-23");
         
         this.hour = hour;
     }
     
     public void setMinute(int minute)
     {
         if (minute<0 || minute>=60)
             throw new IllegalArgumentException("Minute must be 0-60");
         this.minute = minute;
         
     }
     
     public void setSecond(int second)
     {
         if (second<0 || second>=60)
             throw new IllegalArgumentException("Seconds must be 0-60");
         this.second = second;
     }
      
     public String toUniversalString()
     {
         return String.format("%02d:%02d:%02d",hour, minute, second);
     }
     
     public String printTime()
     {
         return String.format("%02d:%02d:%02d",hour, minute, second);
     }
}



public class Ex3 
{
    public static void main(String[] args) 
    {                                           
        try 
        {
            Time1 t1 = new Time1(24,67,56);
            System.out.println(t1.printTime());
        }
        catch(Exception e)
        {       
            System.out.println(e.getMessage());
        }
        finally
        {
            System.out.println("Done");
            
        }
        System.out.println("End of the progress");
    }
   
}
