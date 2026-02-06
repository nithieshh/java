import java.util.Scanner;

public class reverse2 {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int n1=n;
        int n2=0;
        int count=0;
        while(n>0){
            n/=10;
            count++;
        }
        int i=0;
        while(i<(count/2)){
            n2=(n2*10)+(n1%10);
            n1/=10;
            i++;
        }
        for (int j=0;j<count;j++){
            n1*=10;
        }
        System.out.println(n1/1000+n2);
    }
}
