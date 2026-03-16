public class Project {
    private String name;
    private String status;
    private int requiredSkill;

    public Project(String name, int requiredSkill) {
        this.name = name;
        this.status = "Starting";
        this.requiredSkill = requiredSkill;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public int getRequiredSkill() {
        return requiredSkill;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void printStatus() {
        System.out.println("Project " + name + " status: " + status);
    }
}