import java.util.ArrayList;
import java.util.List;

public class Company {
    private String name;
    private List<Department> departments;

    public Company(String name) {
        this.name = name;
        this.departments = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addDepartment(Department department) {
        departments.add(department);
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public double getTotalSalary() {
        return departments.stream()
                .flatMap(d -> d.getEmployees().stream())
                .mapToDouble(Employee::getSalary)
                .sum();
    }

    public void printAllStatuses() {
        for (Department dept : departments) {
            for (Project proj : dept.getProjects()) {
                proj.printStatus();
            }
        }
    }
}