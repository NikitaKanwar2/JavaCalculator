import java.util.Scanner;

public class calculator1 {
    public static void main(String args []){
         //Calculator using switch case
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();
        System.out.println("Enter operator:");
        char operator = sc.next().charAt(0);
        switch(operator){
            case '+': System.out.println(a + b);
            break;
            case '_': System.out.println(a - b);
            break;
            case '*': System.out.println(a * b);
            break;
            case '/': System.out.println(a / b);
            break;
            case '%': System.out.println(a % b);
            break;
            default: System.out.println("invalid operator");
        }
    }
}
