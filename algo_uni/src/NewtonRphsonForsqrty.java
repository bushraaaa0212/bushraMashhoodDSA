import java.io.*;

public class NewtonRphsonForsqrty {
    public static double sqrt(long n, double epsilon) {
        if (n == 0 || n == 1) return n;

        double x = n; // initial guess
        while (true) {
            double next = 0.5 * (x + n / x);
            if (Math.abs(x - next) < epsilon) // stop when difference is small enough
                break;
            x = next;
        }
        return x;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        long n = Long.parseLong(br.readLine());
        double epsilon = 1e-6;
        double squarert = sqrt(n, epsilon);
        bw.write(String.format("%.10f", squarert));
        bw.flush();
    }
}

