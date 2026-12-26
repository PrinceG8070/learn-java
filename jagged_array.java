public class jagged_array {
    public static void main(String[] a)
    {
        int num[][] = new int[3][];  //jagged array
        num[0] = new int[4];
        num[1] = new int[2];
        num[2] = new int[3];
        // look like this: colume must be defined
        // _ _ _ _
        // _ _
        // _ _ _
        for(int i=0 ; i<num.length ; i++)
        {
            for(int j=0 ; j<num[i].length ; j++)
            {
                num[i][j]=(int)(Math.random()*100);
            }
        }

        for(int n[]:num)
        {
            for(int m:n)
            {
                System.out.print(m+" ");
            }
            System.out.println();
        }
       

    }
}
