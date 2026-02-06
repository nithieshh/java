import java.util.Scanner;

public class six {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int j = 1;
        for (int i=n;i>=1;i--){
            j=j*i;
        }
        System.out.println(j);
    }
}
