import java.util.*;
public class cumulativeSumNegative{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int sum=0;
        //stop processing the input after the sum becomes negative
        //a do while loop will be used
        do{
            int num=ss.nextInt();
            sum+=num;
            System.out.println(num);
        }while(sum>=0);
    }
}
