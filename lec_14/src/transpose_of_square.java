public class transpose_of_square{
    public static void display(int[][] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
                System.out.print(arr[i][j]+" ");
            System.out.println();
        }
    }
    public static void transpose(int[][] arr)
    {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=i+1; j<arr[i].length; j++)
                {
                    int t=arr[i][j];
                    arr[i][j]=arr[j][i];
                    arr[j][i]=t;
                }
        }
    }
    public static void main(String[] args) {
        int[][] arr={{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        display(arr);
        transpose(arr);
        System.out.println();
        display(arr);

    }
}
