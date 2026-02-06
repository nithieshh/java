import java.util.Scanner;

public class abcstr {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the value");
        String str = sc.nextLine();
        for (int i=0;i<str.length();i++){
            int ch = str.charAt(i);
            if((char)(ch+1)<='z'){
                System.out.println((char)(ch+1));
            }
            else {
                System.out.println('a');
            }
        }
    }
}
