
class Parent {
    void show() { System.out.println("Parent class"); }
}
class Child extends Parent {
    void showChild() { System.out.println("Child class"); }
}


class Animal {
    void eat(){ System.out.println("Animal eats"); }
}
class Dog extends Animal { void bark(){ System.out.println("Dog barks"); } }
class Cat extends Animal { void meow(){ System.out.println("Cat meows"); } }


abstract class Vehicle { abstract void start(); }
class Bike extends Vehicle { void start(){ System.out.println("Bike starts"); } }


interface A { void msgA(); }
interface B { void msgB(); }
class C implements A, B {
    public void msgA(){ System.out.println("Message A"); }
    public void msgB(){ System.out.println("Message B"); }
}


class Parent2 { void show(){ System.out.println("Parent2"); } }
class Child2 extends Parent2 { void show(){ System.out.println("Child2"); } }

public class InheritancePrograms {
    public static void main(String[] args) {
        Child ch = new Child();
        ch.show(); ch.showChild();

        Dog dog = new Dog(); dog.eat(); dog.bark();
        Cat cat = new Cat(); cat.eat(); cat.meow();

        Vehicle v = new Bike(); v.start();

        C obj = new C(); obj.msgA(); obj.msgB();

        Parent2 p = new Child2(); p.show(); 
    }
}

