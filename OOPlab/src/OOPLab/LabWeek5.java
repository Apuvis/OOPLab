package OOPLab;


class Circle
{       
   private final static double PI = 3.141519;
   private int radius;
             
   public Circle(int radius)
   {
       setRadius(radius);
   }
   
   public void setRadius(int radius)
   {
       this.radius = radius;
   }
   
   public double computeArea()
   {        
       double area;
       area = PI*radius*radius;
       
       return area;
   }                        
   
}


public class LabWeek5
{
    public static void main(String[] args) 
    {                                           
        Circle circ1 = new Circle(5);           
        Circle circ2 = new Circle(10);          
        Circle circ3 = new Circle(15);
         
        System.out.println("Area="+ circ1.computeArea());
        System.out.println("Area="+ circ2.computeArea());
        System.out.println("Area="+ circ3.computeArea());
    }
            
}
