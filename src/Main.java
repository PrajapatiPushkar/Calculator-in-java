import java.util.Scanner;

public class Main {

    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("Welcome to my Calculator");

        Main obj = new Main();

        char ch = obj.getOperator();

        if (ch == '?'){
            System.out.println("Wrong operator! please enter valid operator");
            return;
        }

        int a = obj.getOperand(1);
        int b = obj.getOperand(2);

        System.out.println("Entered numbers are " + a + " , " + b);

        obj.calculate(ch, a, b);
    }

    public void calculate(char op, int num1, int num2){

        switch (op){

            case '+':
                System.out.println("Result is " + (num1 + num2));
                break;

            case '-':
                System.out.println("Result is " + (num1 - num2));
                break;

            case '*':
                System.out.println("Result is " + (num1 * num2));
                break;

            case '/':
                if(num2 == 0){
                    System.out.println("Division by zero not allowed");
                } else {
                    System.out.println("Result is " + (num1 / num2));
                }
                break;

            case '%':
                System.out.println("Result is " + (num1 % num2));
                break;
        }
    }

    public boolean isOperatorValid(String userInput){

        if (userInput.length() != 1){
            return false;
        }

        char ch = userInput.charAt(0);

        return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%';
    }

    public int getOperand(int inputNumber){

        System.out.println("Enter operand " + inputNumber + ": ");

        return sc.nextInt();
    }

    public char getOperator(){

        System.out.println("Enter operator:");
        System.out.println("+  -  *  /  %");

        String userInput = sc.next();

        if (isOperatorValid(userInput)){
            return userInput.charAt(0);
        }

        return '?';
    }
}