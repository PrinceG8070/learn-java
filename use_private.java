class Student {

    private void calculateResult() {
        System.out.println("Pass");
    }

    public void display() {
        calculateResult(); // Allowed
    }
}

public class use_private {
    public static void main(String[] args) {

        Student s = new Student();

        // s.calculateResult(); // Error

        s.display();
    }
}