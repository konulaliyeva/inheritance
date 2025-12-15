public class Developer extends EmployeeSuper{
    final private double salary;
    public Developer(double salary) {
        this.salary = salary;
    }
    @Override
    void calculateSalary() {
        System.out.println("The salary is: " + salary);
    }
}
