public class Main {
    public static void main(String[] args) {

        Employee androidDev = EmployeeFactory.getEmployee(new AndroidDeveloperFactory());

        System.out.println(androidDev.getRole());    
        System.out.println(androidDev.getSalary());  

        Employee webDev = EmployeeFactory.getEmployee(new WebDeveloperFactory());
        
        System.out.println(webDev.getRole());       
        System.out.println(webDev.getSalary());     
    }
}
