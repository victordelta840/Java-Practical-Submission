Problem Statement 2:
2. Write a program to count number of even and odd elements in an array and display the counts. Accept values of any array elements from the user. (Use concept of for loop, if -else statements, Single dimension array).

Code :
import java.util.Scanner;

public class EvenOddCount {
    public static void main(String[] args) {

        int i, count_Even = 0, count_Odd = 0, n;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Size of an array:");
        n = sc.nextInt();

        int a[] = new int[n];

        for (i = 0; i < n; i++) {
            System.out.println("Enter the Element " + (i + 1) + ":");
            a[i] = sc.nextInt();
        }

        System.out.println("The array you entered is:");

        for (i = 0; i < n; i++) {
            System.out.println(a[i]);
        }

        for (i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                count_Even++;
            } else {
                count_Odd++;   
            }
        }

        System.out.println("\nThe Even Numbers are: " + count_Even);
        System.out.println("The Odd Numbers are: " + count_Odd);

        sc.close();
    }
}
