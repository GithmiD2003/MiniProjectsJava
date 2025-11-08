import java.util.Scanner;

public class calculator {
    public  static void main(String[] args){

        Scanner scanner=new Scanner(System.in);

        double num1;
        double num2;
        char operator;
        double result;

        System.out.println("Enter your first number:");
        num1 = scanner.nextInt();

        System.out.println("Enter the operator (+ - * / ^ % ): ");
        operator = scanner.next().charAt(0);

        System.out.println("Enter your second number: ");
        num2 = scanner.nextInt();

        switch(operator){
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> result = num1 / num2;
            case '%' -> result = num1 % num2;
            default -> {
                System.out.println("Invalid input");
                return;
            }
        }
        System.out.println(result);

        scanner.close();
    }
}
