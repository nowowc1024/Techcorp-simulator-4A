public class Main {

    // Example from the document
    public static int calculateWork(int skill) {
        return skill;
    }

    // Exercise 1: method returning salary
    public static double getSalary(double salary) {
        return salary;
    }

    // Exercise 2: method adding two skill values
    public static int addSkills(int a, int b) {
        return a + b;
    }

    // Exercise 3: method printing a project status
    public static void printStatus(String status) {
        System.out.println(status);
    }

public class Main {

    // Example from the document
    public static int calculateWork(int skill) {
        return skill;
    }

    // Exercise 1: method returning salary
    public static double getSalary(double salary) {
        return salary;
    }

    // Exercise 2: method adding two skill values
    public static int addSkills(int a, int b) {
        return a + b;
    }

    // Exercise 3: method printing a project status
    public static void printStatus(String status) {
        System.out.println(status);
    }

    public static void main(String[] args) {

        // Create company
        Company techCorp = new Company("TechCorp");

        // Create departments
        Department engineering = new Department("Engineering");
        Department marketing = new Department("Marketing");

        techCorp.addDepartment(engineering);
        techCorp.addDepartment(marketing);

        // Create employees
        Employee alice = new Employee("Alice", 8, 80000, "Software Engineer");
        Employee bob = new Employee("Bob", 7, 75000, "Designer");
        Employee charlie = new Employee("Charlie", 6, 70000, "Manager");

        engineering.addEmployee(alice);
        engineering.addEmployee(bob);
        marketing.addEmployee(charlie);

        // Create projects
        Project webApp = new Project("Web Application", 15);
        Project mobileApp = new Project("Mobile App", 12);

        engineering.addProject(webApp);
        engineering.addProject(mobileApp);

        // Example calls
        int result = calculateWork(8);
        System.out.println("Work calculated: " + result);

        double salary = getSalary(80000);
        System.out.println("Salary: " + salary);

        int totalSkill = addSkills(5, 7);
        System.out.println("Total skill: " + totalSkill);

        printStatus("Project is starting...");

        // Simulation
        System.out.println("\nCompany: " + techCorp.getName());
        System.out.println("Total salary expenditure: " + techCorp.getTotalSalary());
        System.out.println("Engineering total skill: " + engineering.getTotalSkill());

        techCorp.printAllStatuses();

        // Update project status
        webApp.setStatus("In Progress");
        mobileApp.setStatus("Completed");

        System.out.println("\nUpdated statuses:");
        techCorp.printAllStatuses();
    }
}
}
