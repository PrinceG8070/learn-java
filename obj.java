public class obj {
    public static void main(String[] args)
    {
        Student s1 = new Student();
        s1.name="Prince";
        s1.rollno =1;
        s1.marks=40;

        Student s2 = new Student();
        s2.name="Lapu";
        s2.rollno =2;
        s2.marks=100;

        Student s3 = new Student();
        s3.name="Parag";
        s3.rollno =3;
        s3.marks=80;

        Student student[] = new Student[3];
        student[0]=s1;
        student[1]=s2;
        student[2]=s3;

        // for(int i=0; i<10000;i++)
        // {
        //     System.out.println(student[1].name+"!!!!😎😎😎😎😎");
        // }

        for(Student n : student)
        {
            System.out.println(n.name);

        }







    }
    
}

class Student{
    
    int rollno;
    String name;
    int marks;
    
}
