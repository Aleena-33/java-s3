import java.util.Scanner;
class Factorial
{
    public static void main(String a[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("enter a digit ");
    int num= sc.nextInt();
    int Factorial =1;
    for(int i=1; i<=num;i++ )
    {
        Factorial*= i;
    }
    System.out.println("Factorial is " +Factorial);
}
}