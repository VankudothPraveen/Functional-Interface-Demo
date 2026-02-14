package org.example.StringOperations;

import java.util.Scanner;

public class StringOps {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Text to Process");
        String input=sc.nextLine();
       TextOpration op;
       boolean run=true;
        while(run) {
            System.out.println("Choose one Option");
            System.out.println("Choose option:");
            System.out.println("1. Shout");
            System.out.println("2. Sleep");
            System.out.println("3. Reverse");
            System.out.println("4.Exit");
            int choice = sc.nextInt();
            switch(choice)
            {
                case 1:
                    op = (text) -> text.toUpperCase()+"!!!";
                    break;
                case 2:
                    op = (text) -> text.toLowerCase() + " :(";
                    break;

                case 3:
                    op = (text) -> new StringBuilder(text).reverse().toString();
                    break;
                case 4:
                    run = false;
                    continue;

                default:
                    System.out.println("Invalid choice");
                    continue;


            }
            String res=op.operate(input);
            System.out.println(res);


        }
    }
}
