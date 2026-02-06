import java.util.Scanner;

public class star {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = 0;i<n;i++){
            for(int s = 0;s<i;s++) {
                System.out.print(" ");
            }
            for (int j=(n-i);j>=1;j--){
                System.out.print(" *  ");
            }
            System.out.println();
        }

    }
}