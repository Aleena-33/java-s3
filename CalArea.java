import java.util.Scanner;

public class CalArea {
  
  
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
   

       
        System.out.println("Enter radius of the circle: ");
        double radius = scanner.nextDouble();
        double areacir = 3.14 * radius*radius;
        System.out.println("Area of Circle: " + areacir);

       
        System.out.print("Enter length of the rectangle: ");
        double length = scanner.nextDouble();
        System.out.print("Enter width of the rectangle: ");
        double width = scanner.nextDouble();
         double arearect = length * width;
        System.out.println("Area of Rectangle: " + arearect);

     
        System.out.print("Enter base of the triangle: ");
        double base = scanner.nextDouble();
        System.out.print("Enter height of the triangle: ");
        double height = scanner.nextDouble();
        double areatri = 0.5 * base * height;
        System.out.println("Area of Triangle: " + areatri);

        
    }
}


