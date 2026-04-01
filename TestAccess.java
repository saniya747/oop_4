package oop_4;

class Parent1 {
    private int a = 10;
    protected int b = 20;
    public int c = 30;
}

class Child1 extends Parent1 {
    void show() {
        System.out.println("Protected: " + b);
        System.out.println("Public: " + c);
    }
}

public class TestAccess {
    public static void main(String[] args) {
        Child1 obj = new Child1();
        obj.show();
    }
}
