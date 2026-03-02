package lec_34_monotonic_stack.leetcodeHomework;

import lec_34_monotonic_stack.histogram;

import java.util.Stack;

public class maximalSquare
{
    //Deque<Integer> st = new ArrayDeque<>();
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
                    if(ht==(r-l-1)) {
                        area = Math.max(area, (r - l - 1) * ht);
                    }
                }
                else{
                    //ye part chalne ka matlab
                    //the element that was left in stack was the first element in the array
                    //that is why, its area is calculated using just r
                    if(ht==r) {
                        area = Math.max(area, ht * r);
                    }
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
                if(ht==(r-l-1)) {
                    area = Math.max(area, (r - l - 1) * ht);
                }
            }
            else{
                if(ht==r) {
                    area = Math.max(area, ht * r);
                }
            }
        }

        return area;
    }

    public static void main(String[] args)
    {
        char[][] matrix1  = {
                {'1','0','1','0','0'},
                {'1','0','1','1','1'},
                {'1','1','1','1','1'},
                {'1','0','0','1','0'}
        };
        char[][] matrix={{'0', '1'}, {'1', '0'}};

        int[] arr=new int[matrix[0].length];
        int ans=0;
        //we will use the largest_Rectangle logic
        //first we will build the histogram from bottom to top
        //we can also build it top to bottom
        for(int i= matrix.length-1;i>=0; i--)
        {
            for(int j=0; j<arr.length; j++) {
                if (matrix[i][j] == '1') {
                    arr[j]++;
                }
                else{
                    arr[j]=0;
                }
            }

            ans=Math.max(ans, calculateArea(arr));
        }
        System.out.println(ans);
    }
}
