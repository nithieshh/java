//import java.util.Scanner;
//
//public class calc {
//    public static void main(String[] args){
//        Scanner in = new Scanner(System.in);
//        System.out.println("enter the first choice:");
//        int a = in.nextInt();
//        do{
//            System.out.println("enter the choice:");
//            int n  = in.nextInt();
//            System.out.println("enter the second choice:");
//            int b= in.nextInt();
//
//            switch (n) {
//                case 1: {
//                    a += b;
//                    System.out.println("addition:" + a);
//                    break;
//                }
//                case 2: {
//                    a -= b;
//                    System.out.println("subtraction:" + a);
//                    break;
//                }
//                case 3: {
//                    a *= b;
//                    System.out.println("multiplication:" + a);
//                    break;
//
//                }
//                case 4: {
//                    a /= b;
//                    System.out.println("division:" + a);
//                    break;
//                }
//                case 5: {
//                    a %= b;
//                    System.out.println("modulus:" + a);
//                    break;
//                }
//                default: {
//                    System.out.println("data incorrect");
//                }
//
//            }
//        }while (true);
//    }
//}


public class calc {
    public static void main(String[] args){
        int i=0;
        while (i<=10) {
            i++;
            if (i == 5)
                continue;
            System.out.println(i);
            i++;
        }
    }
}