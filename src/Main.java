public class Main {
    static void main() {
  Animal cat = new Cat();
   cat.sound();
    Animal dog = new Dog();
    dog.sound();
    Employee emp = new Employee("Ali", 25,2000);
    emp.setSalary(3000);
    emp.employeeInfo();
    Shape square = new Square(15.2, 20);
    Shape circle = new Circle(7.5);
    square.area();
    circle.area();

  ElectricCar car = new ElectricCar();
  car.drive();
  EmployeeSuper manager = new Manager(5000);
  EmployeeSuper developer = new Developer(3000);
  manager.calculateSalary();
  developer.calculateSalary();

    }
}
