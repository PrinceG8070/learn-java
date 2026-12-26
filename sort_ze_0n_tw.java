public class sort_ze_0n_tw {
    public static void main(String[] args)
    {
        int arr[]={1,2,0,1,2,0,0,1};
        for(int i=0;i<arr.length;i++)
        {
            for(int j=1;j<arr.length;j++)
            {
                if(arr[i]>arr[j] && i!=j && i<j)
                {
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(int n:arr)
        {
            System.out.println(n);
        }   
            
    }
    
}
