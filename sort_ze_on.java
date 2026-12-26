public class sort_ze_on {
    public static void main(String[] args)
    {
        int arr[]= {1,0,0,1,1,0,0,0,1,0};
        int temp=-1;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=1;j<arr.length;j++)
            {
                if(arr[i]==1 && arr[j]==0 && i!=j && i<j)
                {
                    temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            
                
            }
        }
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]);
        }
        
    }
    
}
