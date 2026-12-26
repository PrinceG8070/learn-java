public class Set_alarm
{
    public static void main(String arg[])
    {
        String day="Monday";

        /*switch(day)
        {
            case "Monday"->System.out.println("7am");
            case "Saturday","Sunday"->System.out.println("6am");
            default->System.out.println("8am");
        }
       switch(day)
        {
            case "Monday"->System.out.println("7am");
            case "Saturday","Sunday"->System.out.println("6am");
            default->System.out.println("8am");
        }
        String result="";
            switch(day)
        {
            case "Monday"->result="7am";
            case "Saturday","Sunday"->result="6am";
            default->result="8am";
        }
       String result="";
       result= switch(day)
        {
            case "Monday"->"7am";
            case "Saturday","Sunday"->"6am";
            default->"8am";
        };
        System.out.println(result);*/

        String result="";
       result= switch(day)
        {
            case "Monday": yield "7am";
            case "Saturday","Sunday": yield "6am";
            default: yield "8am";
        };
        System.out.println(result);
    }

}
