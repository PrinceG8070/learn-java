import java.util.Scanner;

public class Ain
{
    public static void main(String[] arg)
    {
        
        Scanner scan = new Scanner(System.in);
        System.out.print("enter your name: ");
        String input=scan.nextLine();

        System.out.println("Entere your age: ");
        int age=scan.nextInt();

        
        System.out.println( input);

        

        scan.close();
    }
}