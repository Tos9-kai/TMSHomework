package homework7.task1;

public class Director implements JobTitleDisplayable {
    private String jobTitle;

    public Director(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    @Override
    public void printJobTitle() {
        System.out.println("Должность: " + this.jobTitle);
    }
}
