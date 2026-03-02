package lec_34_monotonic_stack;
import java.util.Scanner;
import java.util.Stack;
public class histogram
{
    public static int  calculateArea(int[] arr)
    {
        Stack<Integer> st=new Stack<>();
        int[] nse=new int[arr.length];
        //traversing the array from left to right
        //pushing onto stack, those indices, jiska next smaller pata karna hai
        st.push(0);
        int area=0;

        for(int i=1; i<arr.length; i++)
        {
            while(!st.isEmpty() && arr[i]<arr[st.peek()])
            {
                int ht=arr[st.pop()]; //jiska area calculate hoga
                //is the element jiska next smaller hai arr[i]
                int r=i;
                if(!st.isEmpty()){
                    //the prev smaller will be the element just below the top element
                    int l=st.peek();
                    area=Math.max(area, (r-l-1)*ht);
                }
                else{
                    //ye part chalne ka matlab
                    //the element that was left in stack was the first element in the array
                    //that is why, its area is calculated using just r
                    area=Math.max(area, ht*r);
                }
            }
            st.push(i);
        }

        int r=arr.length;
        while(!st.isEmpty()){
            //area calculation of elements jo bach gaye in stack,
            // jinke next smaller nhi mile
            //for these r=arr.length;
            int ht=arr[st.pop()];
            //r is aready calculated
            if(!st.isEmpty()){
                int l=st.peek();
                area=Math.max(area, (r-l-1)*ht);
            }
            else{
                area=Math.max(area, (r*ht));
            }
        }

        return area;
    }
    public static void main(String[] args) {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++) arr[i]=ss.nextInt();

        int ans=calculateArea(arr);
        System.out.println(ans);
    }

}
