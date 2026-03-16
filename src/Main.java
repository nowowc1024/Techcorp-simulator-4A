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

        // Example call from the document
        int result = calculateWork(8);
        System.out.println(result);

        // Exercise calls
        double salary = getSalary(8000);
        System.out.println(salary);

        int totalSkill = addSkills(5, 7);
        System.out.println(totalSkill);

        printStatus("Project is starting...");
    }
}
