package ArrayQuestions.ReverseArrayThrougPointer;

class ReverseArray
{
    void reverseArray(int array[])
    {
        int left = 0;
        int right = array.length-1;

        while (left < right) {
            
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }

        for (int i=0; i<array.length; i++)
        {
            System.out.print(array[i] + " ");
        }
    }
}
// ============================ MAIN CLASS ===============================
public class Main {
    public static void main(String[] args) {
        
        ReverseArray arr = new ReverseArray();
        int arrary[] = {1,2,3,4,5};
        arr.reverseArray(arrary);
    }
}
