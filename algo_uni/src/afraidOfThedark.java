import java.util.*;
public class afraidOfThedark
{
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt(); //first line of input has n and then p
        int p=ss.nextInt();
        int[] houses=new int[p+1];

        //filling in the difference array
        for(int i=1; i<=n; i++)
        {
            int x=ss.nextInt();
            int r=ss.nextInt();
            int l=x-r;
            if(l<0)
            {
                l=0;
            }
            int right= x+r;
            if(right>=houses.length-1)
            {
                right=houses.length-2;
            }
            houses[l]+=1;
            houses[right+1]-=1;
        }//O(n)

        //calculating the prefix sum
        int[] psum=new int[p+1];
        psum[0]=houses[0];
        for(int i=1; i<psum.length; i++)
        {
            psum[i]=psum[i-1]+houses[i];
        }//O(p)


        //computing the maximum length of dark path
        int ans=0, sum=0;
        //from index 0 to p
        for(int i=0; i<=p; i++)
        {
            if(psum[i]!=1)
            {
                sum++;
                ans=Math.max(sum, ans);
            }
            else{
                sum=0;
            }
        }//O(p)
        System.out.println(ans);
    }
}
