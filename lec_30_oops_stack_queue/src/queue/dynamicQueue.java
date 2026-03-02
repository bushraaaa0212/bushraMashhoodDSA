package queue;

public class dynamicQueue extends queue
{
    @Override
    public void Enqueue(int item) throws Exception
    {
        if(isFull())
        {
            int[] new_arr=new int[arr.length*2];
            //our queue was implemented in a circular way
            //therefore, copying concept heer will be different
            for (int i = 0; i < arr.length; i++) {
                int idx=(front+i)%arr.length;
                new_arr[i]=arr[idx];
            }
            arr=new_arr;
            front=0;
        }
        super.Enqueue(item);
    }
}
