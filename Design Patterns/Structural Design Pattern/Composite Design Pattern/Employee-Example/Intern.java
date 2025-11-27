//Leaf

class Intern implements Employee {
    
    private String name;

    public Intern(String name) {
        this.name = name;
    }

    public void showDetails() {
        System.out.println("Intern: " + name);
    }
}
