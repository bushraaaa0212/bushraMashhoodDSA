public class basic_functions
{
    public static int fact(int n)
    {
        //head
        if(n==1 || n==0)
            return 1;
        int f=fact(n-1);
        return n*f;
    }
    public static void PD(int n)
    {
        if(n==1)
        {
            System.out.println(1);
            return;
        }
        System.out.println(n);
        PD(n-1);
    }

    public static void PI(int n)
    {
        if(n==1)
        {
            System.out.println(1);
            return;
        }
        PI(n-1);
        System.out.println(n);
    }

    public static int search(int arr[], int i, int item)
    {
        if(i>=arr.length)
            return -1;
        if(arr[i]==item)
            return i;
        return search(arr, i+1, item);
    }

    public static int fact_tail(int n, int ans)
    {
        //but this is not tail, recursion se waaps aakr hi multiply hoga
        //therefore this code is of head
      if(n==0 || n==1)
          return 1;
//      return n*fact_tail(n-1);
        return fact_tail(n-1, ans*n);
    }

    public static void main(String[] args)
    {
        int n=5;
//        System.out.println(fact(n));
//        PD(5); 5 4 3 2 1
//        PI(5); 1 2 3 4 5
        int[] arr={1, 2, 5, 4, 3, 4, 7, 4, 3, 6};
        int item=4;
        System.out.println(search(arr, 0, item));

    }
}
