public class EmployeeFactory {

    public static Employee getEmployee(String type) {

        if (type == null) return null;


        else if (type.trim().equalsIgnoreCase("ANDROID")) {
            return new AndroidDeveloper();
        } 
        
        else if (type.trim().equalsIgnoreCase("WEB")) {
            return new WebDeveloper();
        }

        return null;
    }
}
