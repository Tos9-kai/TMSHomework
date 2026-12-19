package homework7.task1;

public class Worker implements JobTitleDisplayable {
    private String jobTitle;

    public Worker(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    @Override
    public void printJobTitle() {
        System.out.println("Должность: " + this.jobTitle);
    }
}
