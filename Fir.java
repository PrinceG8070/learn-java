class Fir {
    public static void main(String[] a)
    {
        /*int num=0;
        long w=12345l;
        short sh=123;
        byte b=127;
        int n=3;
        int result= n%2==0?10:20;

        char c='p';
        System.out.println(result);

        int n=2;
        switch (n) {
            case 1:
                System.out.println("one");
                break;
            case 2:
                System.out.println("two");
                break;
        
            default:
                break;
        }
       String day="sunday";
        switch(day){
            case "sunday","saturday":
                System.out.println("6am");
                break;

            case "monday":
                
                System.out.println("7am");
                break;

            default:
                System.out.println("8am");
                break;
        }
                

        String day="sunday";
        switch(day){
            case "sunday","saturday" -> System.out.println("6am");
            case "monday" -> System.out.println("7am");
            default -> System.out.println("8am");
        }
            */

         String day="sunday";
         String result="";
        switch(day){
            case "sunday","saturday" -> result="6am";
            case "monday" -> result="7am";
            default -> result="8am";
        }
        System.out.println(result);

        



    }
    
}
