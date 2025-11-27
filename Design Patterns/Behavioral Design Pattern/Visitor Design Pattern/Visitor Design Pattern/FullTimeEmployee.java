public class FullTimeEmployee implements Employee {
    String name;
    double salary;

    public FullTimeEmployee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }

    public void accept(EmployeeVisitor visitor) {
        visitor.visit(this);
    }
}