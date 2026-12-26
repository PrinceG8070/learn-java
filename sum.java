class sum{
    public static void main(String[] args)
    {
        int n1=7;
        int n2=3;
        int c=1;
        int z=n1&n2;
        while(z!=0)
        {        
        z=n1&n2;
        c=(n1^n2)^((n1&n2)<<1);
        }
        System.out.println(c);
    }
}