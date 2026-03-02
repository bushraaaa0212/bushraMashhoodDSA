import java.util.*;
public class colorStamps
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int t=ss.nextInt();
        while(t!=0) {
            int n = ss.nextInt();
            ss.nextLine();
            String s = ss.nextLine();
            if (n == 1 && s != "W") {
                System.out.println("NO");
                continue;
            }
            int red = 0, blue = 0;
            for (int i = 0; i < n; i++) {
                char ch = s.charAt(i);
                if (ch == 'W') {
                    if ((red == 0 && blue != 0) || (red != 0 && blue == 0)) {
//                        System.out.println("NO");
                        break;
                    }
                    red = 0;
                    blue = 0;
                } else {
                    if (ch == 'R')
                        red++;
                    else
                        blue++;
                }
            }
            if ((red == 0 && blue != 0) || (red != 0 && blue == 0)) {
                System.out.println("NO");
                continue;
            }
            System.out.println("YES");
            t--;
        }
    }
}
