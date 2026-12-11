
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

class PatientNotFoundException extends Exception {
    public PatientNotFoundException(String message) {
        super(message);
    }
}

class DuplicatePatientException extends Exception {
    public DuplicatePatientException(String message) {
        super(message);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class InvalidFeeException extends Exception {
    public InvalidFeeException(String message) {
        super(message);
    }
}

class Hospital {
    int PatientId;
    String PatientName;
    int Age;
    String Disease;
    double ConsultationFee;

    Hospital(int PatientId, String PatientName,
          int Age, String Disease,
          double ConsultationFee ) {

        this.PatientId = PatientId;
        this.PatientName = PatientName;
        this.Age = Age;
        this.Disease = Disease;
        this.ConsultationFee = ConsultationFee;
    }

    void display() {
        System.out.println("Patient ID: " + PatientId);
        System.out.println("Patient Name: " + PatientName);
        System.out.println("Age: " + Age);
        System.out.println("Disease: " + Disease);
        System.out.println("Consultation Fee: " + ConsultationFee);
        System.out.println("------------------------");
    }
}

public class HospitalManagementSystem {
//Map<K,V> k-key ,v-value
    static HashMap<Integer, Hospital> Hospitals =
            new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Add Patient
    static void addPatient() throws DuplicatePatientException, InvalidAgeException, InvalidFeeException  {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (Hospitals.containsKey(id)) {
            throw new DuplicatePatientException(
                    "Patient ID already exists!");
        }

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int Age = sc.nextInt();

        System.out.print("Enter Disease: ");
        String Disease = sc.next();

        System.out.print("Enter Fee : ");
        double ConsultationFee = sc.nextDouble();

        if (ConsultationFee <= 0) {
            throw new InvalidFeeException(
                    "Fee must be greater than zero!");
        }

        Hospital m = new Hospital(id, name, Age,
        		Disease ,ConsultationFee );

        Hospitals.put(id, m);

        System.out.println("Patient Register Succesfully!");
    }

    // Display All Patient
    static void displayPatient() {

        if (Hospitals.isEmpty()) {
            System.out.println("No Patient Register!");
            return;
        }

        for (Map.Entry<Integer, Hospital> entry :
                Hospitals.entrySet()) {

            entry.getValue().display();
        }
    }

    // Search Patient
    static void searchPatient() throws PatientNotFoundException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        if (!Hospitals.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        Hospitals.get(id).display();
    }

    // Update Patient
    static void updatePatient() throws PatientNotFoundException, InvalidAgeException, InvalidFeeException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!Hospitals.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        Hospital m = Hospitals.get(id);

        System.out.print("Enter New Patient Name: ");
        m.PatientName = sc.nextLine();

        System.out.print("Enter Age: ");
        m.Age = sc.nextInt();

        System.out.print("Enter Disease: ");
        m.Disease = sc.next();

        System.out.print("Enter Consultation Fee: ");
        double ConsultationFee = sc.nextDouble();

        if (ConsultationFee <= 0) {
            throw new InvalidFeeException(
                    "Invalid Fee!");
        }

        m.ConsultationFee = ConsultationFee;

        System.out.println("Patient Register successfully!");
    }
    
    //Search by Disease
    static void searchByDisease() {

        sc.nextLine();

        System.out.print("Enter Disease: ");
        String Disease = sc.nextLine();

        boolean found = false;

        for (Hospital m : Hospitals.values()) {

            if (m.Disease.equalsIgnoreCase(Disease)) {
                m.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Patient fount with this Disease!");
        }
    }

    // Delete Patient
    static void removePatient() throws PatientNotFoundException {

        System.out.print("Enter Patient ID: ");
        int id = sc.nextInt();

        if (!Hospitals.containsKey(id)) {
            throw new PatientNotFoundException(
                    "Patient not found!");
        }

        Hospitals.remove(id);

        System.out.println("Patient remove successfully!");
    }

    
   

    public static void main(String[] args) {

        int choice = 0;

        do {
            try {
                System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Patient");
                System.out.println("2. Display All Patient");
                System.out.println("3. Search Patient");
                System.out.println("4. Update Patient");
                System.out.println("5. Search By Disease");
                System.out.println("6. Remove Patient");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        addPatient();
                        break;

                    case 2:
                        displayPatient();
                        break;

                    case 3:
                        searchPatient();
                        break;

                    case 4:
                        updatePatient();
                        break;

                    case 5:
                    	searchByDisease();
                        break;

                    case 6:
                    	removePatient();
                        break;

                    case 7:
                        System.out.println("Thank you!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (PatientNotFoundException |
                     DuplicatePatientException |
                     InvalidAgeException |
                     InvalidFeeException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (InputMismatchException e) {

                System.out.println("Please enter valid input!");
                sc.nextLine();

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }

        } while (choice != 7);

        sc.close();
    }
}
