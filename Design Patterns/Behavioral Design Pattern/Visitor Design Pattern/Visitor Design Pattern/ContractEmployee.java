public class ContractEmployee implements Employee {
    String name;
    int hours;
    double hourlyRate;

    public ContractEmployee(String name, int hours, double hourlyRate) {
        this.name = name;
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    public String getName() { return name; }
    public int getHours() { return hours; }
    public double getHourlyRate() { return hourlyRate; }

    public void accept(EmployeeVisitor visitor)
    {
        visitor.visit(this);
    }
}
