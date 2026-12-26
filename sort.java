public class sort {
    public static void main(String[] args)
    {
        int arr[]={1,2,3,4,9,6};
        boolean found=true;
        // for(int i=0;i<arr.length;i++)
        // {
        //     for(int j=1;j<arr.length;j++)
        //     {
        //         if(arr[i]>arr[j])
        //         {
        //             found=false;
        //             break;
        //         }
                
        //     }
        //     System.out.println(found);
        //     break;
        // }

        int i=1;
        int j=i-1;
        while(i<arr.length)
        {
            j=i-1;
            if(arr[i]<arr[j])
            {
                found=false;
                break;
            }
            i++;
        }
        System.out.println(found);
        
        
    }
    
}
