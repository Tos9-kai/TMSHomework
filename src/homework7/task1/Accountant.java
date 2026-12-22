package homework7.task1;

public class Accountant implements JobTitleDisplayable {
    private String jobTitle;

    public Accountant(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    @Override
    public void printJobTitle() {
        System.out.println("Должность: " + this.jobTitle);
    }
}
