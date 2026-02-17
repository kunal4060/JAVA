import java.util.Scanner;

class Student {
    int id;
    String name;

    void read() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student id: ");
        id = sc.nextInt();
        
        // Consume the remaining newline character
        sc.nextLine();
        System.out.println("Enter student name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

public class ArrayObjectsDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        
        // Consume the remaining newline character
        sc.nextLine();

        Student[] s = new Student[n];   // array of objects

        // create and read objects
        for (int i = 0; i < n; i++) {
            s[i] = new Student();   // object creation
            s[i].read();
        }

        System.out.println("\nStudent Details:");
        // display objects
        for (int i = 0; i < n; i++) {
            s[i].display();
        }

        sc.close();
    }
}