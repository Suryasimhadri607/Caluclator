import java.util.Scanner;

public class Caluclator {
    static double add(double a, double b){
        return a+b;
    }
    static double subtract(double a, double b){
        return a-b;
    }
    static double multiply(double a, double b){
        return a*b;
    }
    static double divide(double a, double b){
        if(b==0){
            System.out.println("error the B value is 0");
            return 0;
        }
        return a/b;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        double num1 = sc.nextDouble();

        System.out.println("Enter Second Number" );
        double num2 = sc.nextDouble();

        System.out.println("Choose operation: + - * /");
        char operator = sc.next().charAt(0);

        double result;

        switch (operator){
            case '+':
                result = add(num1, num2);
                break;
            case '-':
                result = subtract(num1, num2);
                break;
            case '*':
                result = multiply(num1, num2);
                break;
            case '/':
                 result =  divide(num1, num2);
                 break;
            default:
                System.out.println("Invalid Operator");
                sc.close();
                return;
        }
        System.out.println("Result:  "+ result);
        sc.close();

    }
}
