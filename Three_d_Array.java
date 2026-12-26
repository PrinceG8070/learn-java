public class Three_d_Array {
    // import java.util.Scanner;

    public static void main(String[] a)
    {
        int num[][][] = new int[3][3][3];
        // Scanner input= new Scanner(System.in);
        for(int i=0 ; i<3 ; i++)
        {
            for(int j=0 ; j<3 ; j++)
            {
                for(int k=0 ; k<3 ; k++)
                {

                
                // System.out.println("Enter the no.: ["+i+"] ["+j+"]");
                 num[i][j][k]=(int)(Math.random()*100);
                //num[i][j]=input.nextInt();
                }
                
            }
        }
        System.out.println("Enter the array is: ");
        for(int i=0 ; i<3 ; i++)
        {
            for(int j=0 ; j<3 ; j++)
            {
                for(int k=0 ; k<3 ; k++)
                {
                System.out.print(num[i][j][k]+ "\t");
                }
            }
            System.out.println();
        }
        // input.close();
    }
}

    
