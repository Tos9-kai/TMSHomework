package homework8.task1;

public class Main {
    public static void main(String[] args) {
        Patient patient = new Patient(1);
        Patient patient1 = new Patient(2);
        Patient patient2 = new Patient(5);
        Therapist therapist = new Therapist();

        therapist.doctor(patient);
        therapist.doctor(patient1);
        therapist.doctor(patient2);
        
    }
}
