package students;

public class student
{
    String name;
    int age;

    //access modifiers: public, private, default, protected
    public student()
    {
        age=0;
    }

    public student(String name, int age)
    {
        this.name=name;
        this.age=age;
    }

    public student(String name)
    {
        this(name, 20);
    }

    public void introduceYourself()
    {
        System.out.println("hello, my name is "+name+" and i am "+age+" years old");
    }

    public static void mentorName(student s)
    {
        //this.name will give error
        //because a nonstatic field method/member
        //cannot be accessed in a static field
        //but to access the correct name, we pass the object's reference
        //explicitly. and use it to use non-static members, methods
        System.out.println("Monu Bhaiya is mentor of "+s.name);
    }

    public void callingMentor()
    {
       mentorName(this); //in intellij, static methods cannot be called through objects
    }

    //even if both classes have the main method it is no problem
    //and the running of one main method will not hinder with the execution of the other
//    public static void main(String[] args) {
//        student s=new student("Bushra", 20);
//    }
}
