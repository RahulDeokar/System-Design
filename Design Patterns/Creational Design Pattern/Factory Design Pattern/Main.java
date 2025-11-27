public class Main {
    public static void main(String[] args) 
    {
        Employee emp1 = EmployeeFactory.getEmployee("ANDROID");
        System.out.println(emp1.getRole());   
        System.out.println(emp1.getSalary());  

        Employee emp2 = EmployeeFactory.getEmployee("WEB");
        System.out.println(emp2.getRole());   
        System.out.println(emp2.getSalary());  
    }
}
