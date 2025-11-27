public class WebDeveloper implements Employee {
    
    @Override
    public String getRole() {
        return "Web Developer";
    }

    @Override
    public int getSalary() {
        return 75000;
    }
}
