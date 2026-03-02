import java.util.*;
public class tripletSum
{
    public static void findTriplets(int[] arr, int target)
    {
        Arrays.sort(arr);
        int n=arr.length;
        Set<String> l1=new HashSet<>();
        //for the first element
        for(int i=0; i<n-2; i++)
        {
            //for duplicates
//            if(i>0 && arr[i]==arr[i-1])
//                continue;
            int left=i+1;
            int right=n-1;
            while(left<right)
            {
                int currentSum=arr[i]+arr[left]+arr[right];
                if(currentSum==target)
                {
                    String ans=arr[i]+", "+arr[left]+" and "+arr[right];

                    l1.add(ans);
                    left++;
                    right--;

                    //duplicacy remove
//                    while(left<right && arr[left-1]==arr[left])
//                        left++;
//                    while(left<right && arr[right+1]==arr[right])
//                        right--;
                }
                else if(currentSum<target)
                    left++;
                else
                    right--;
            }
        }
        ArrayList<String> sortedl1 = new ArrayList<>(l1);
        Collections.sort(sortedl1);

        // Print the unique triplets.
        for (String triplet : sortedl1) {
            System.out.println(triplet);
        }
    }
    public static void main(String[] args)
    {
        Scanner ss=new Scanner(System.in);
        int n=ss.nextInt();
        int[] arr=new int[n];
        for(int i=0; i<n; i++)
        {
          arr[i]=ss.nextInt();
        }
        int target=ss.nextInt();
        findTriplets(arr, target);

    }
}
