package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class sorting {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int size = in.nextInt();
        int[] arr=new int[size];
        for (int i=1;i<size;i++){
            arr[i]=in.nextInt();
        }
        for (int i=0;i<size;i++){
            for (int j=i+1;j<size;j++){
                if (arr[j]>arr[i]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}