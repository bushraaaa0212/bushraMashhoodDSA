import java.util.Optional;

public class grade_card
{
    public static void main(String[] args)
    {
       int m=48;
       if(m>=75)
           System.out.print("A");
       else if(m>=65)
           System.out.print("B");
       else if(m>=55)
           System.out.print("C");
       else if(m>=45)
           System.out.print("pass");
       else
           System.out.print("fail");
    }
}
