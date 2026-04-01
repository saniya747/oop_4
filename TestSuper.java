package oop_4;

class Animal2 {
    String name;

    Animal2(String name) {
        this.name = name;
    }
}

class Dog2 extends Animal2 {
    Dog2(String name) {
        super(name);
    }

    void show() {
        System.out.println("Dog name: " + name);
    }
}

public class TestSuper {
    public static void main(String[] args) {
        Dog2 d = new Dog2("Buddy");
        d.show();
    }
}