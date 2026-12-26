package what_is_java;
abstract class A
{
    public abstract void show();    
}

class B extends A{
    public void show()
    {
        System.out.println("I am form B class");
    }
}
    
public class Abstract_key {
    public static void main(String[] args){
        A obj = new B();
        obj.show();
    }
}
