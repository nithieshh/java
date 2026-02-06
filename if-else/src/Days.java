import java.util.*;

class Days {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int a = 0;
        System.out.println("enter the mark:"a);
        a = in.nextInt();

        if (a >= 100 && a <= 80) {
            System.out.println("good mark");
        } else if (a >= 80 && a <= 35) {
            System.out.println("average mark");
        } else {
            System.out.println("poor mark");
        }

    }
}