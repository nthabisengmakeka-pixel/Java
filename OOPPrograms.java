package OOP;
class Car {
    String model;
    int year;
    void display() { System.out.println("Car: " + model + ", Year: " + year); }
}

class BankAccount {
    double balance;
    void deposit(double amt){ balance += amt; }
    void withdraw(double amt){
        if(amt <= balance) balance -= amt;
        else System.out.println("Insufficient funds");
    }
    void showBalance(){ System.out.println("Balance: " + balance); }
}

class Shape {
    void area(){ System.out.println("Area unknown"); }
}

class Circle extends Shape {
    double radius;
    Circle(double r){ radius = r; }
    void area(){ System.out.println("Circle area: " + (3.14*radius*radius)); }
}

class Rectangle extends Shape {
    double length, width;
    Rectangle(double l, double w){ length=l; width=w; }
    void area(){ System.out.println("Rectangle area: " + (length*width)); }
}

public class OOPPrograms{
    public static void main(String[] args) {
        Car car = new Car();
        car.model = "Toyota"; car.year = 2022; car.display();

        BankAccount acc = new BankAccount();
        acc.deposit(1000); acc.withdraw(500); acc.showBalance();

        Shape c = new Circle(5);
        Shape r = new Rectangle(4,6);
        c.area(); r.area();
    }
}
