class Calculations
{
    int Addition(int a, int b)
    {
       return a + b;
    }

    int sub(int a, int b)
    {
        return a - b;
    }

    int mul(int a, int b)
    {
        return a * b;
    }

    double div(int a, int b)
    {
        return a / b;
    }

    int mod(int a, int b)
    {
        return a % b;
    }

}

public class Calculator01 {
    
    public static void main(String[] args)
    {
        // without creating an object --static method
        // System.out.println(Calculations.Addition(2,3));

        //by creating object
        Calculations c1 = new Calculations();
        System.out.println(c1.Addition(2,3));
        System.out.println(c1.sub(2,3));
        System.out.println(c1.mul(2,3));
        System.out.println(c1.div(2,3));
        System.out.println(c1.mod(2,3));
        c1.Addition(2,3);

    
    }
}
