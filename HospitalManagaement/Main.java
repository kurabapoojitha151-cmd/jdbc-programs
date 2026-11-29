import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        int choice;

        do {
            System.out.println("\n===== HOSPITAL PATIENT MANAGEMENT =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient");
            System.out.println("6. Display Doctor Details");
            System.out.println("7. Exit");
            System.out.print("Enter Your Choice: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String doctorName = sc.nextLine();

                    System.out.print("Enter Consultation Fee: ");
                    double fee = Double.parseDouble(sc.nextLine());

                    Patient p = new Patient(
                        id, name, age, disease, doctorName, fee
                    );

                    dao.registerPatient(p);
                    break;

                case 2:
                    dao.displayPatients();
                    break;

                case 3:
                    System.out.print("Enter Patient ID to Search: ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    dao.searchPatient(searchId);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Doctor Name: ");
                    String newDoctor = sc.nextLine();

                    dao.updateDoctor(updateId, newDoctor);
                    break;

                case 5:
                    System.out.print("Enter Patient ID to Delete: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    dao.deletePatient(deleteId);
                    break;

                case 6:
                    Doctor d = new Doctor(
                        "Dr. Rahul", 40, "Cardiologist"
                    );

                    d.displayDetails();
                    break;

                case 7:
                    System.out.println("Exiting Hospital System...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }
}