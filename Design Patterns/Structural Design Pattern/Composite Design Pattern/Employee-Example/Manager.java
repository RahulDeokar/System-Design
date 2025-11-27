//Composite

import java.util.ArrayList;
import java.util.List;

class Manager implements Employee {
  
    private String name;

    private List<Employee> team = new ArrayList<>(); 

    public Manager(String name) {
        this.name = name;
    }

    public void addEmployee(Employee emp) {
        team.add(emp);
    }

    public void showDetails() {
        System.out.println("Manager: " + name);
        for (Employee e : team) {
            e.showDetails(); 
        }
    }
}
