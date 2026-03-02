package encapsulation;

public class student_client
{
    public static void main(String[] args) throws Exception {
        student s = new student("Raj", 24, 618);
        System.out.println("Hey");
        System.out.println(s.getRoll());
        s.setAge(-9);

        System.out.println(s.getAge());
        System.out.println("Bye");
    }
}
