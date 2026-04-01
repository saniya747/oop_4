package oop_4;

class Person1 {
    protected String address = "Biratnagar";
}

class Employee1 extends Person1 {
    String department = "IT";

    void display() {
        System.out.println("Address: " + address);
        System.out.println("Department: " + department);
    }
}

public class TestProtected {
    public static void main(String[] args) {
        Employee1 e = new Employee1();
        e.display();
    }
}
