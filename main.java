/*import java.util.Scanner;

public class main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the 1st no.: ");
        int num1=sc.nextInt();
        System.out.print("Enter the 1st no.: ");
        int num2=sc.nextInt();

        cal cla= new cal();
        int result=cla.add(num1,num2);
        System.out.println("the add of " + num1+ " and " +num2+" is: " +result);

        sc.close();
        

    }

}
class cal{
    public int add(int a,int b)
    {
        int r=a+b;
        return r;

    }

    
}*/

import java.util.Scanner;

public class main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the 1st no.: ");
        int num1=sc.nextInt();
        System.out.print("Enter the 1st no.: ");
        int num2=sc.nextInt();
        int result=cal.add(num1,num2);
        System.out.println("the add of " + num1+ " and " +num2+" is: " +result);

        sc.close();
        

    }

}
class cal{
    public static int add(int a,int b)
    {
        int r=a+b;
        return r;

    }

    
}

