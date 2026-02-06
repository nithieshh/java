import java.util.Scanner;

public class task {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the input:");
        String str = sc.nextLine();
        System.out.println(str);
        for (int i=str.length()/2+1;i<str.length();i++){
            System.out.println(i);
            switch (str.charAt(i)){
                case '+':{
                    System.out.println("Addition");
                    break;
                }
                case '-':{
                    System.out.println("subctraction");
                    break;
                }
                case '*':{
                    System.out.println("multiplication");
                    break;
                }
                case'/':{
                    System.out.println("division");
                    break;
                }
                case'%':{
                    System.out.println("modulus");
                    break;
                }
                default:{
                    System.out.println("enter valid details");
                }
            }
        }
    }
}
