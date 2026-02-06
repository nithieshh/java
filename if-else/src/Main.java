import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter value for a:");
        int a = sc.nextInt();
        System.out.println("enter value for b:");
        int b = sc.nextInt();
        System.out.println("enter value for c:");
        int c = sc.nextInt();
        System.out.println("enter value for d:");
        int d = sc.nextInt();

        if (a > b) {
            if (a > c) {
                System.out.println("a is greater");
            } else {
                System.out.println("c is greater");
            }
        }
        else  {
            if (b > c) {
                System.out.println("b is greater");
            } else if (d > a) {
                System.out.println("d is greater");
            } else {
                System.out.println("c is greater");
            }
        }
    }
}