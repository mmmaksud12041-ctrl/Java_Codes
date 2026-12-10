import java.util.Arrays;
public class Array_Sum {
    public static void main(String[] args){
        int[] num = {2,4,5,7,8,6,1};        //Array
        int sum = 0;

        for (int i = 0;i < num.length;i++){    //Adding array elements using for loop
            sum += num[i];
        }

        Arrays.sort(num);        //sorting the array in ascending order

        System.out.println("Sum of Array: "+sum);        //array sum
        System.out.println("Sorted Array: "+Arrays.toString(num));        //sorted array

        
    }
}
