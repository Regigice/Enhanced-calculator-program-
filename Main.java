import java.util.Scanner;
public class Main {

    //weight conversion program
    public static void main(String[] args){



     Scanner scanner = new Scanner(System.in);

       double num1;
       double num2;
       char operator;
       double result;
       boolean validOperation = true;

       System.out.print("Enter the first number: ");
       num1 = scanner.nextInt();

       System.out.print("Enter an operator (+, -, /, *,");
       operator = scanner.next().charAt(0);

        System.out.print("Enter the second number: ");
        num2 = scanner.nextInt();


        if(operator == '+'){
            result = num1+num2;

            System.out.print(" the result is " + result);

        }

        else if(operator == '-'){

            result = num1-num2;
            System.out.println("the result is " + result);
        }

        else if(operator == '*'){
             result = num1*num2;
             System.out.println("the result is " + result);

        }

         else if(operator == '/'){

             result = num1/num2;
             System.out.println("the result is " + result);
        }

         scanner.close();


    }
}
