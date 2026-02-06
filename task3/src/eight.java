import java.util.Scanner;

public class eight {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("enter the number :");
        int n = in.nextInt();
        for(int i=2;i<=n;i++){
            if(n%i==0){
                System.out.println("prime number");
            }
            else{
                System.out.println("composite number");
            }
        }
    }
}