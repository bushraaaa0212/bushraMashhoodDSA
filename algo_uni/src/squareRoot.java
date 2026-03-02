import java.io.*;
import java.util.Objects;

public class squareRoot
{
    public static double sqrt(long n, double epsilon)
    {
        double l=0;
        double r=n;
        while(r-l>epsilon)
        {
            double mid=l+((r-l)/2.0);
            if((mid*mid)<n)//0
                l=mid;
            else
                r=mid;
        }
        return r;
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        long n=Long.parseLong(br.readLine());
        double epsilon=1e-6;  //10 power -6
        double squarert=sqrt(n, epsilon);
        bw.write(String.format("%.10f",squarert));
        bw.flush();
    }
}
