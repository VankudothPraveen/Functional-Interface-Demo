package org.example.ClassPractice;

public class Calculator {
    public void compute(int a, int b, MathOperation op)
    {
        int res=op.operate(a,b);
        System.out.println(res);
    }
}
