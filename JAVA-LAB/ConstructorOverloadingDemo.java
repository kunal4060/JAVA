public class ConstructorOverloadingDemo {
    int x, y;
    double m, n;

    // Constructor with integer parameters
    ConstructorOverloadingDemo(int x1, int y1) {
        x = x1;
        y = y1;
    }

    // Constructor with double parameters
    ConstructorOverloadingDemo(double m1, double n1) {
        m = m1;
        n = n1;
    }

    void intresult() {
        System.out.println("Integer addition is " + (x + y));
    }

    void doubleresult() {
        System.out.println("Double addition is " + (m + n));
    }

    public static void main(String[] args) {
        ConstructorOverloadingDemo s1 = new ConstructorOverloadingDemo(10, 20);
        s1.intresult();
        
        ConstructorOverloadingDemo s2 = new ConstructorOverloadingDemo(2.5, 3.5);
        s2.doubleresult();
    }
}