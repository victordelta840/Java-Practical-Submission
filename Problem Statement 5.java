Problem Statement 5 :
5. String based operations: Develop a program to demonstrate the use of String class and Boxing concepts (Boxing and Unboxing).

import java.util.Scanner;
public class Stringop {
    public static void main(String [] args)
    {
        String Str_1 , Str_2 , result;
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the First string:\t");
        Str_1 = sc.nextLine();
        System.out.println("Enter the Second string:\t");
        Str_2 = sc.nextLine();
        result = Str_1 + " " + Str_2;
        System.out.println("The Concate String is :\t" + result);
        System.out.println("The String in uppercase is :\t" + result.toUpperCase());
        System.out.println("The String in lowercase is :\t" + result.toLowerCase());
        System.out.println("Enter the of an int type :\t");
        int a = sc.nextInt();
        Integer a_Int = a;
        System.out.println("The value is in int type is :\t" + a);
        System.out.println("The value is in Integer type is :\t" + a_Int);
        System.out.println("The value of Integer having size :\t" + a_Int.SIZE);
        System.out.println("Enter the of an Integer type :\t");
        Integer b = sc.nextInt();
        int b1 = b;
        System.out.println("The value is in Integer type is :\t" + b);
        System.out.println("The value is in int type is :\t" + b1);
        
    }
    
}


