import java.util.Scanner;

public class ControlStructuresDemo {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
         
        // if-else
        int n;
        System.out.println("Enter any number:");
        n = s.nextInt();
        if(n % 2 == 0)
            System.out.println("Given number is even Number");
        else
            System.out.println("Given number is Odd number");
        
        // Switch statement
        System.out.println("Arithematic operations Using switch case");
        System.out.print("Enter first number: ");
        int a = s.nextInt();

        System.out.print("Enter second number: ");
        int b = s.nextInt();

        System.out.println("Choose an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int ch = s.nextInt();

        switch (ch) {
            case 1:
                System.out.println("Addition = " + (a + b));
                break;

            case 2:
                System.out.println("Subtraction = " + (a - b));
                break;

            case 3:
                System.out.println("Multiplication = " + (a * b));
                break;

            case 4:
                if (b != 0) {
                    System.out.println("Division = " + (a / b));
                } else {
                    System.out.println("Cannot divide by zero");
                }
                break;

            default:
                System.out.println("Invalid choice");
        }
        
        // While loop
        int i = 2;   
        System.out.println("Even numbers series are using while loop:");
        while (i <= 10) {
            System.out.print(i + " ");
            i = i + 2;   
        }
        System.out.println();

        //do-while loop
        int j = 1;   
        System.out.println("Odd numbers series are using do-while:");
        do {
            System.out.print(j + " ");
            j = j + 2;   
        } while (j <= 10);
        
        System.out.println();
        
        //for loop
        System.out.println("Printing number series using for loop:");
        for(int k = 10; k <= 15; k++) {
            System.out.print(k + " ");
        }
        System.out.println();
        
        // break and continue
        System.out.println("Break statement demo");
        for(int p = 10; p <= 15; p++) {
            if(p == 12)
                continue;
                
            if(p == 14)
                break;
            
            System.out.print(p + " ");
        }
        
        s.close();
    }
}