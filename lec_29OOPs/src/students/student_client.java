package students;

public class student_client
{
    public static void main(String[] args) {
        student s1=new student("Bushra");

        student s2=new student("Fareeha", 15);
        student s3=new student();



//        s1.name="Bushra";
//        s1.age=20;
        s1.introduceYourself();
        s2.introduceYourself();
        s3.introduceYourself();

        //static methods are called using class name
        student.mentorName(s1);


    }
}
