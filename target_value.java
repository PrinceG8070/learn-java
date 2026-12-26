import java.util.Scanner;
public class target_value {
    public static void main(String[] a)
    {
        int num[]= new int[5];
        int i=0;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the target no.:");
        int target=input.nextInt();

        System.out.print("Enter the no. in sorted manner:");
        while(i<num.length)
        {
            num[i]=input.nextInt();
            i++;
        }
        int start=0;
        int end=num.length-1;
        while(start<end)
        {
            if(num[start]+num[end]==target)
            {
                break;
            }
            else if(num[start]+num[end]>target)
            {
                end--;
            }
            else if(num[start]+num[end]<target)
            {
                start++;
            }

        }
        System.out.println("index :"+start+","+end);
        if(num[start]+num[end]!=target)
        {
            System.out.println("There is not anynumber is present whose addition is same as target or enter the valid number !!!!!!!");
        }

    }
}
