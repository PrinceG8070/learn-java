package what_is_java;

/**
 * inner_class
 */
class A{
    public void dis()
    {
        System.out.println("Class A");

    }
    class B{
        public void show()
        {
            System.out.println("class B");
        }
    }
}
public class inner_class {

    public static void main(String[] args)
    {
        A obj = new A();
        obj.dis();

        A.B obj1 = obj.new B();
        obj1.show();
    }
}