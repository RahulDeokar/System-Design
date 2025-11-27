public interface EmployeeVisitor {
    void visit(FullTimeEmployee emp);
    void visit(ContractEmployee emp);
}
