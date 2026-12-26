package what_is_java;

/**
 * Anonymous_inner_class
 */
class A{
    void show()
    {
        System.out.println("normal Class");
    }
}
public class Anonymous_inner_class {
    public static void main(String[] args)
    {
        A obj = new A(){
            void show()
            {
                System.out.println("Anonymous_inner_class");
            }
        };
        obj.show();
    }
}