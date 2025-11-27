public class Main {
    public static void main(String[] args) {

        Employee emp1 = new FullTimeEmployee("Rahul", 60000);
        Employee emp2 = new ContractEmployee("Akash", 120, 500);

        EmployeeVisitor salaryVisitor = new SalaryCalculatorVisitor();

        emp1.accept(salaryVisitor);
        emp2.accept(salaryVisitor);



        ContractEmployee emp3 = new ContractEmployee("Akash", 120, 500);
        emp3.getHours();

    }
}
