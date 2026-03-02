package encapsulation;

public class student
{
    //private members are accessible only inside the same class
    //they+ getter, setter are used for encapsulation

    private String name = "kaju";
    private int roll = 16;
    private int age = 21;


    public student() {
                this("rajesh", 17, 18);
    }

    public student(String name, int age, int roll_no) {
        this.name = name;
        this.age = age;
        this.roll = roll_no;
    }

    //getter function
    public String getName() {
		return this.name;
	}

    //setter function
	public void setName(String name) {
		 this.name=name;
	}

    public int getRoll() {
        return roll;
    }

    //method 1
    public void setRoll(int roll) throws Exception
    {
        if(roll<0)
        {
            throw new Exception("brdr roll number cannot be negative in nsut");
        }
        this.roll=roll;
    }

    public int getAge() {
        return age;
    }

    //method 2
    public void setAge(int age)
    {
        try{
            if(age<0)
                throw new Exception("bhai age kabhi negative hoti hai kya?");
            this.age=age;
        }
        catch (Exception e){
            e.printStackTrace();
        }
        finally {
            System.out.println("finally block alwasy gets executed");
        }
    }
}
