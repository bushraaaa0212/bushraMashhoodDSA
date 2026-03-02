package stack;

public class dynamicStack extends stack
{
    //using array list instead of arrays
    //but poora logic firse arrayList se toh nahi bnayenge
    //we will use inheritane

    @Override //push method
    public void push(int item) throws Exception//only this method causes a problem
    {
        //when array is full
        //make new array of size*2
        //and copy the entire array in the new array plus the new item
        //we will use the parent class' function isFull() in the child class
        if(isFull()){ //this.isFull() can also be used
            int[] new_arr=new int[arr.length*2];
            for(int i=0; i<arr.length; i++) new_arr[i]=arr[i];
            arr=new_arr;
            //puraani waali array ko garbage collector (a module that runs periodically) le jaayega
        }
        //we could have written idx logic as in push of stack class
        //but that means repeating some code
        //a good developer would never do that
        //therefore we will call the stack class' push method
        //push(item) recursive call
        //how to call the same function that is present in the parent class?
        //we will use the super keyword
        super.push(item);
        //since stack push has exception handling, we have to add throws exception here
    }

    public static void main(String[] args) throws Exception{
        dynamicStack st=new dynamicStack();
        //since this class does not have a constructor,
        //iske parent class ka constructor chalega
        //aur parent ke data members initialise ho jaayenge

    }
}
