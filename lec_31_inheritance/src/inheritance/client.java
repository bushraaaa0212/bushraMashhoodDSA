package inheritance;

public class client
{
    public static void main(String[] args) {
        //case 1
        p obj=new p();
        //all functions and data members of p are accessible
        //p mein toh kuchh inheritance hai hi nahi
        //obj cannot  be type-casted into type c because
        // even if c inherits p
        //p does not depend on c
        //compiler allows this
        //but at run time there will be error

        //System.out.println(((c)obj).d);
        //obj.fun();

        //case 2
        p obj1=new c();
        //obj1.d2; gives an error during compile time
        //run time mein heap mein object banega of type c
        //par compile time mein to reference variable ka type p hai
        //because reference variable is of type p
        //but object is of type c;

        //but during run time, toh obj ko c ke data members bhi dikhenge
        //then how to solve this compile time issue?
        //use type casting
        System.out.println(((c)obj1).d); //2 because of typecasting
        System.out.println(obj1.d); //1 because reference variable is of type p


        //kiska fun chalna chahiye?
        obj1.fun();
        //without typecasting kaise c ka method chal rha hai?
        //because of runtime polymorphism: method overriding (happens in inheritance only)
        //runtime polymorphism: id does not matter reference variable kis type ka hai
        //jiska object ban raha hai, pehle uske blueprint mein dhundhege
        //kyu? because child bana hai, toh wo enhanced hoga
        //therefore, through this method, we can never access the functions (having same name) of the parent class
        //to do that go in case 1
        //in short: a common function in parent/student class always gets executed of child.

        //case-3
        //c obj2=new p(); //this object creation is not allowed in java
        //compile time error is better than runtime error
        //p is not inheriting c
        //toh aisa nahi ho skta ki p ka object bane aur c type ka reference variable

        //case- 4
        c obj3=new c();
        System.out.println(obj3.d);
        System.out.println(obj3.d2);
        System.out.println(obj3.d1);
        System.out.println(((p)obj3).d); //type casting is allowed here
        obj3.fun();
        obj3.fun1();
        obj3.fun2();
        //even here we cannot access fun of class p
        //because of function overriding

        //Multiple and Multilevel inheritance
        //sabka parent: Object class (inherited by every class by default)
        //multiple inheritance is implemented in java through INTERFACE




    }
}
