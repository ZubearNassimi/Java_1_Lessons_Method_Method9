package Lessons.Method;

import javax.swing.*;

public class Method9
{
    private static double a; //declaring a class variable
    private static double b; //must have class variable if no Input,
    //class variable will be available to all the methods in the class.

    public static double max() // no input but with return type
    {
        if (a>b)
            return a;
        else
            return b;
    }
    public static void main (String[]args)
    {
        a = Double.parseDouble(JOptionPane.showInputDialog("Enter first number"));
        b = Double.parseDouble(JOptionPane.showInputDialog("Enter second number"));

        double result = max();
        System.out.println("Maximum of "+a+" and "+b+" is "+result);
    }
}
//program always starts with main method.
//2. Method with no input but with return type
