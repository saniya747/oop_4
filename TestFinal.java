package oop_4;

final class FinalClass1 {
    void display() {
        System.out.println("Final class method");
    }
}

class Parent2 {
    final void show() {
        System.out.println("Final method");
    }
}

class Child2 extends Parent2 {
    // cannot override
}

public class TestFinal {
    public static void main(String[] args) {
        Parent2 p = new Parent2();
        p.show();
    }
}
