class Employee {
    // Instance variables
    int eid;
    String name;
    String dname;

    // Method to set values
    void setData(int r, String ename, String dept) {
        eid = r;
        name = ename;
        dname = dept;
    }

    // Method to retrieve values
    void getData() {
        System.out.println("Employee id: " + eid);
        System.out.println("Name: " + name);
        System.out.println("Department : " + dname);
    }
}

public class InstanceMethodsDemo {
    public static void main(String[] args) {
        // Instantiating object
        Employee e1 = new Employee();

        // Setting values
        e1.setData(101, "John", "Accounts");

        // Retrieving values
        e1.getData();
    }
}