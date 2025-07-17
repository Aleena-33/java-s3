import java.util.Scanner;
class Evenodd
{
    public static void main(String a[])
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a digit");
        int n= sc.nextInt();
        if(n%2==0)
        {
            System.out.println("Even number");
        
        }
        else{
            System.out.println("Odd number");
        }
}
}