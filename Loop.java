public class Loop {
    public static void main(String arg[]){
        /*int i=5;
        while(i!=0)
        {
            System.out.println("hi " + i);
            int j=1;
            while(j<=3)
            {
                System.out.println("bye " + j + i);
                j++;
            }
            i--;
        }

        System.out.println(i);*/
    
    int i=5;
        do
        {
            System.out.println("hi " + i);
            int j=1;
            while(j<=3)
            {
                System.out.println("bye " + j + i);
                j++;
            }
            i--;
        }while(i!=0);

        System.out.println(i);
    }
    
}
