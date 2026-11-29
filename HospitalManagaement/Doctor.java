public class Doctor extends Person {

    private String specialization;

    public Doctor(String doctorName, int age, String specialization) {
        super(doctorName, age);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public void displayDetails() {
        System.out.println("Doctor Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Specialization: " + specialization);
    }
}