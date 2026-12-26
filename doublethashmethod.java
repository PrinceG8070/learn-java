public class doublethashmethod {
    public static void main(String[] args)
    {
        int arr[]={12,1,2,3,4,5,6};
        int target=14;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=1;j<arr.length;j++)
            {
                if(arr[i]+arr[j]==target)
                {
                    System.out.println("i= "+i+"j= "+j);
                    break;
                }

            }
        }
    }
}

    

