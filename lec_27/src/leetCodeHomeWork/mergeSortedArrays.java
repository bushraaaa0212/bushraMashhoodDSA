package leetCodeHomeWork;

//https://leetcode.com/problems/merge-sorted-array/
public class mergeSortedArrays
{
    public void merge(int[] nums1, int m, int[] nums2, int n)
    {
        int[] ans=new int[n+m];
        int i=0, j=0, k=0;

        while(i<m && j<n)
        {
            if(nums1[i]<nums2[j])
            {
                //copy into ans and increment i
                ans[k]=nums1[i];
                i++;
            }
            else{
                ans[k]=nums2[j];
                j++;
            }
            k++;
        }

        while(i<m)
        {
            ans[k]=nums1[i];
            i++;
            k++;
        }

        while(j<n)
        {
            ans[k]=nums2[j];
            j++;
            k++;
        }


        //copy the elements of ans into nums1
        for(int l=0; l<m+n; l++)
        {
            nums1[l]=ans[l];
        }
    }
}
