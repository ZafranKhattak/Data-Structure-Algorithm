package ArrayQuestions.ReverseAnArray;
class Array 
{
    public void array(int array[])
    {
        for(int i=array.length-1; i>=0; i--)
        {
            System.out.print(array[i] + " ");
        }
    }
}
// ================== MAIN CLASS ====================
public class Main {
    public static void main(String[] args) {
        
        Array arr= new Array();
         int arrary[] = {1,2,3,4,5,6,7,8,9};
        arr.array(arrary);
    }    
}
