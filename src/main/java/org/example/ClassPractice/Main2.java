package org.example.ClassPractice;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main2 {
    public static void main(String[] args)
    {   //Function
        Function<String,Integer>fun=(s)->s.length();
        int res=fun.apply("Praveen");
        System.out.println("Result:"+res);
        //unary operator
        Function<String,String>fun2=String::toUpperCase;
        String res3=fun2.apply("prajnvdbs");
        System.out.println(res3);
        //Binary Operator
        BinaryOperator<Integer>fun3=Integer::sum;
        Integer res4=fun3.apply(4,5);
        System.out.println("Result4:"+res4);

        //predicate
        Predicate<Integer>tes=(num)->num > 10;
        boolean rs=tes.test(4);
        System.out.println(rs);
        Predicate<String>pred=(str)->str.startsWith("s");
        System.out.println(pred.test("sjvnskdvb"));
        System.out.println(pred.test("kdufnudn"));
        //Consumer
        Consumer<String>con=(s)->System.out.println(s.toUpperCase());
        con.accept("praveen");
        //

    }
}
