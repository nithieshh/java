import java.util.Scanner;

public class greater_than {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int n1 = n;
        int n2 = 0;
        while (n > 0) {
            n2 = (n2*10)+(n%10);
            n=n/10;
        }
        if (n1>n2){
            System.out.println(n1);
        }
        else{
            System.out.println(n2);
        }
    }
}
