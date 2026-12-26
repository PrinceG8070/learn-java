// import java.util.Scanner;
public class Two_D_Array {

    public static void main(String[] a)
    {
        int num[][] = new int[3][4];
        // Scanner input= new Scanner(System.in);
        for(int i=0 ; i<3 ; i++)
        {
            for(int j=0 ; j<4 ; j++)
            {
                // System.out.println("Enter the no.: ["+i+"] ["+j+"]");
                num[i][j]=(int)(Math.random()*100);
                //num[i][j]=input.nextInt();
                
            }
        }
        System.out.println("Enter the array is: ");
        for(int i=0 ; i<3 ; i++)
        {
            for(int j=0 ; j<4 ; j++)
            {
                System.out.print(num[i][j]+ "\t");
            }
            System.out.println();
        }
        // input.close();
    }
}
