import java.util.Scanner;

public class two {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("input:");
        int n = in.nextInt();

        System.out.println("even: ");
        for(int i=0;i<=n;i+=2){
            System.out.println(i);
        }
        System.out.println("odd: ");
        for (int i=1;i<=n;i+=2){
            System.out.println(i);
        }
    }
}
