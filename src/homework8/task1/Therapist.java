package homework8.task1;

public class Therapist extends Doctor {
    @Override
    public void treat() {
        System.out.println("Терапевт проводит осмотр.");
    }

    public void doctor (Patient patient) {
        if (patient.getTreatmentPlan() == 1) {
            patient.setDoctor(new Surgeon());
        } else if (patient.getTreatmentPlan() == 2) {
            patient.setDoctor(new Dentist());
        } else {
            patient.setDoctor(this);
        }
        patient.getDoctor().treat();
    }

}
