import java.util.Scanner;

public class abc {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value");
        String str = sc.nextLine();
        for (int i=0;i<str.length();i++){
            int ch = str.charAt(i);
            if(str.charAt(i)=='Z' || str.charAt(i)=='z'){
                System.out.println((char)(ch-25));
            }
            else if (str.charAt(i)=='a') {
                System.out.println((char) (ch - 32));
            }
            else {
                System.out.println((char) (ch+1));
            }
        }
    }
}
