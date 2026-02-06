import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("enter the date DD/MM/YYYY:");
        in.useDelimiter("[/\\n]");
        int DD = in.nextInt();
        int MM = in.nextInt();
        int YYYY = in.nextInt();

        if(DD>=1 && DD<=31){
            if(MM>=1 && MM<= 12){
                if(YYYY>= 0 && YYYY<= 2025){
                    System.out.println("valid date");
                }
            }
        }
        else {
            System.out.println("invalid date");
        }
    }
}