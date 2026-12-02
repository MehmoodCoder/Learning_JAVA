// Student ID: 2026-702

public class LabAccess {
    public static void main(String[] args) {
        System.out.println("Student ID: 2026-702");

        boolean hasValidCard = true;
        boolean completedSafetyTraining = false;
        int age = 19;
        boolean workstationAvailable = true;

        if (age < 0) {
            System.out.println("Invalid age input.");
            return;
        }

        boolean admitted = hasValidCard && completedSafetyTraining;

        if (admitted) {
            System.out.println("Admission: Admitted");
        } else {
            System.out.println("Admission: Not Admitted");
        }

        if (age < 18) {
            System.out.println("Supervision: Supervision Warning Required");
        } else {
            System.out.println("Supervision: No Supervision Warning");
        }

        if (admitted && workstationAvailable) {
            System.out.println("Reservation: Reservation Approved");
        } else {
            System.out.println("Reservation: Reservation Denied");
        }
    }
}