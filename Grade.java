import java.util.Scanner;
class Grade 
{
    public static void main(String[] args){   
    Scanner scanner =new Scanner(System.in);
    System.out.println("Enter the mark");
    int mark = scanner.nextInt();
    if(mark >= 90 && mark <=100){
        System.out.println("A GRADE");}
        else if(mark >= 80){ 
        System.out.println("B GRADE");
        }else if(mark >= 70){ 
        System.out.println("C GRADE");
        }else if(mark >= 60){ 
        System.out.println("D GRADE");
        }else if(mark >= 50){ 
        System.out.println("E GRADE");
        }else if(mark >= 0){ 
        System.out.println("B FAILED!");
        }else { 
        System.out.println("INVALID GRADE");
        }
    }
}