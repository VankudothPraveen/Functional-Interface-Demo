package org.example.ClassPractice;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Greeting gm = () -> System.out.println("hello good morning");
        gm.greet();
//        MathOperation op=(int a,int b)->a+b;
//        int res=op.operate(10,20);
//        System.out.println(res);
        Calculator c=new Calculator();
        c.compute(22,33,(a,b)->a*b);
    }
}

