public class Manager extends EmployeeSuper{
    final private double salary;

    Manager(double salary) {
        this.salary = salary;
    }

   @Override
    void calculateSalary() {
       System.out.println("The salary is: " + salary);
   }
}
