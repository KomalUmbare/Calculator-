import java.util.Scanner;

class Calculations
{
    double addition(double a, double b)
    {
        return a + b;
    }

    double subtraction(double a, double b)
    {
        return a - b;
    }

    double multiplication(double a, double b)
    {
        return a * b;
    }

    double division(double a, double b)
    {
        return a / b;
    }

    double modulus(double a, double b)
    {
        return a % b;
    }
}

public class Calculator3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Calculations c1 = new Calculations();

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();    //nextDouble() reads a floating point number entered by the user.

        System.out.print("Enter operator (+, -, *, /, %): ");
        char operator = sc.next().charAt(0);  //next() reads the user's input as a String.
                                              //charAt(0) extracts the first character.

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        switch(operator)
        {
            case '+': 
                System.out.println("Result: " + c1.addition(a, b));
                break;

            case '-': 
                System.out.println("Result: " + c1.subtraction(a, b));
                break;

            case '*':
                System.out.println("Result: " + c1.multiplication(a, b));
                break;

            case '/':
                if(b != 0)
                {
                System.out.println("Result: " + c1.division(a, b));
                }
                else
                {
                System.out.println("Error: Division by zero is not allowed.");
                }
                break;

            case '%':
                if(b != 0)
                {
                System.out.println("Result: " + c1.modulus(a, b));
                }
                else
                {
                System.out.println("Error: Modulus by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
