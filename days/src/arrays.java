import java.util.*;
public class arrays {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the size of the array:");
        int size = in.nextInt();
        int arr[] = new int[size];
        for(int i=0;i<size;i++){
            System.out.println("enter the input: ");
            arr[i] = in.nextInt();
        }
        System.out.println("the output is:");
            for (int i = 0; i < size; i++) {
//                if (arr[i] % 2 == 0) {
//                    System.out.println("even: " + arr[i]);
//                } else {
//                    System.out.println("odd: " + arr[i]);
//                }
                System.out.println( arr[i]);

            }

    }
}
