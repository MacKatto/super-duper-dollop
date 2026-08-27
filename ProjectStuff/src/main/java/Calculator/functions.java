package Calculator;

public class functions {



    public double add (double a, double b){return (a+b);}
    public double subtract (double a, double b){return (a-b);}
    public double divide (double a, double b) throws ArithmeticException{return (a/b);}
    public double multiply (double a, double b) {return (a*b);}
    public double power (double a, double b) throws ArithmeticException{
        double res=a;
        for (int i=0;i<b;i++) res *= a;
        return res;
    }

}
