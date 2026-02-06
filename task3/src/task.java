import java.util.Scanner;

public class task {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
       for (int i=1;i<=3;i++){
        for (int j=1;j<=n;j++){
            System.out.print(j+" ");
        }
        System.out.println();
        for(int k=n;k>=1;k--){
            System.out.print(k+" ");
        }
        System.out.println();
        }
    }
}
