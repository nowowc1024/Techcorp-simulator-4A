public class Employee {
    private String name;
    private int skill;
    private double salary;
    private String role;

    public Employee(String name, int skill, double salary, String role) {
        this.name = name;
        this.skill = skill;
        this.salary = salary;
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public int getSkill() {
        return skill;
    }

    public double getSalary() {
        return salary;
    }

    public String getRole() {
        return role;
    }

    public void setSkill(int skill) {
        this.skill = skill;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int calculateWork() {
        return skill;
    }
}