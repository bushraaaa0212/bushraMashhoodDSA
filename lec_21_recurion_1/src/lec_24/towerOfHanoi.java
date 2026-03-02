package lec_24;

public class towerOfHanoi
{
    public static void TOH(int n, String src, String help, String des)
    {
        if(n==0)
            return;
        TOH(n-1, src, des, help);
        System.out.println("move disc "+n+" from "+ src+" to "+des);
        TOH(n-1, help, src, des);
    }
    public static void main(String[] args) {
        TOH(3, "A", "B", "C");
    }
}
