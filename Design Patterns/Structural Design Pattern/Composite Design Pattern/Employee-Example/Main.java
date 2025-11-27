public class Main {
    public static void main(String[] args) {

        Developer dev1 = new Developer("Rahul", "Senior Developer");
        Developer dev2 = new Developer("Priya", "Junior Developer");
        Intern intern =  new Intern("Chintu");


        Manager manager1 = new Manager("Sonal");
        manager1.addEmployee(dev1);
        manager1.addEmployee(dev2);
        manager1.addEmployee(intern);


        Manager generalManager = new Manager("Mr. BigBoss");
        generalManager.addEmployee(manager1);


        generalManager.showDetails();
    }
}
