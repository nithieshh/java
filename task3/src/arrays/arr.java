package arrays;

import java.util.Scanner;

public class arr {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of array");
        int size = in.nextInt();
        int arr[]= new int[size];
        System.out.println("enter the array value");
        for(int i=0;i<size;i++){
            arr[i]= in.nextInt();
        }
    }
}