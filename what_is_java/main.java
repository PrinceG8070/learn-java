package what_is_java;

/**
 * main
 */
public class main {
    public static void main(String[] rg){
    int num=7;
    Integer num1 = num;  //auto-boxing
    int num2 = num1.intValue(); //unboxing
    int num3 = num1;    //auto-unboxing
    System.out.println(num1);

    String str="12";
    int num4 = Integer.parseInt(str);
    System.out.println(num4*2);
    }
}