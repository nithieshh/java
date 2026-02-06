import java.util.Scanner;

public class seven {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("input:");
        int n = sc.nextInt();
        int odd = 0,even=0;

        for(int i=0;i<=n;i+=2){
            even+=i;
        }
        System.out.println("even: " + even);

        for (int i=1;i<=n;i+=2){
            odd+=i;
        }
        System.out.println("odd: " + odd);
    }
}