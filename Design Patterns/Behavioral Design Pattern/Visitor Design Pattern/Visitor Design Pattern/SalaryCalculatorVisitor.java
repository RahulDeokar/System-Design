public class SalaryCalculatorVisitor implements EmployeeVisitor {
    public void visit(FullTimeEmployee emp) {
        System.out.println(emp.getName() + " - Monthly Salary: ₹" + emp.getSalary());
    }

    public void visit(ContractEmployee emp) {
        double total = emp.getHours() * emp.getHourlyRate();
        System.out.println(emp.getName() + " - Contract Salary: ₹" + total);
    }
}
