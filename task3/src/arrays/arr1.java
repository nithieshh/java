package arrays;

import java.util.Arrays;

public class arr1 {
    public static void main(String[] args){
        int arr[] = {21,12,3,51,43};
        Arrays.sort(arr);
        System.out.println(arr);
        System.out.println(Arrays.toString(arr));
        int arr2[]= Arrays.copyOf(arr,5);
        System.out.println(Arrays.toString(arr2));
        Arrays.sort(arr2);
        System.out.println(Arrays.equals(arr,arr2));


    }
}
