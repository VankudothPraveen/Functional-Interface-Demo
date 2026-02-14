package org.example.IntegerOperations;
import java.util.Scanner;
import java.util.function.BinaryOperator;


public class Main3 {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the first number");
        Double a=sc.nextDouble();
        System.out.println("enter the second number");
        Double b=sc.nextDouble();


        while(true)
        {
            System.out.println("1.add");
            System.out.println("2.sub");
            System.out.println("3.divide");
            System.out.println("4.Multiplication");
            System.out.println("5. mod Division");
            System.out.println("6.Power");
            System.out.println("7.exit");
            System.out.println("enter your choice");
            int choice=sc.nextInt();
            switch(choice)
            {
                case 1:

                    BinaryOperator<Double> fun=(x,y)->x+y;
                    double res1=fun.apply(a,b);
                    System.out.println(res1);
                    break;
                case 2:

                    BinaryOperator<Double>fun1=(k,l)->k-l;
                    Double res2=fun1.apply(a,b);
                    System.out.println(res2);
                    break;
                case 3:

                    BinaryOperator<Double>fun2=(e,f)->e/f;
                    Double res3=fun2.apply(a,b);
                    System.out.println(res3);
                    break;
                case 4:

                    BinaryOperator<Double>fun3=(i,j)->i*j;
                    double res4=fun3.apply(a,b);
                    System.out.println(res4);
                    break;
                case 5:

                    BinaryOperator<Double>fun4=(m,n)->m%n;
                    Double res5=fun4.apply(a,b);
                    System.out.println(res5);
                    break;
                case 6:
                    BinaryOperator<Double>fun5= Math::pow;
                    Double res6=fun5.apply(a,b);
                    System.out.println(res6);
                case 7:
                    System.out.println("Exiting");
                    System.exit(0);



            }
        }
    }
}
