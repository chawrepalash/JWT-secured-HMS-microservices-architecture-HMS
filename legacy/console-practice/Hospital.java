import java.util.*;

// Main Class
public class Hospital {

    public static void main(String[] args) {

        // Inventory
        Inventory inventory = new Inventory();
        inventory.addItem("Gloves", 100);
        inventory.addItem("Masks", 50);

        // Wards
        WardRoom generalWard = new WardRoom("General", 10, false);
        WardRoom icuWard = new WardRoom("ICU", 5, true);

        // Staff
        Doctor d1 = new Doctor(101, "Dr. Sharma", "Cardiology");
        Nurse n1 = new Nurse(201, "Priya", "Night Shift");

        // Patient
        Patient p1 = new Patient(
                1,
                "Rahul",
                "9876543210",
                "Fever",
                "19-05-2026"
        );

        // Admit Patient
        Admit admit1 = new Admit(p1);

        admit1.assignWard(generalWard);

        admit1.assignStaff(d1);
        admit1.assignStaff(n1);

        // Inventory Usage
        inventory.useItem("Gloves", 5);
        inventory.useItem("Masks", 2);

        // Finance
        Finance bill1 = new Finance(p1);
        bill1.addBill(2000);
        bill1.addBill(500);

        // Display Details
        admit1.showDetails();

        inventory.showInventory();

        bill1.showBill();

        // Discharge
        admit1.dischargePatient("25-05-2026");
    }

    // =========================
    // ABSTRACT CLASS (Abstraction)
    // =========================
    abstract static class Staff {
        private int staffId;
        private String name;

        public Staff(int staffId, String name) {
            this.staffId = staffId;
            this.name = name;
        }

        public int getStaffId() {
            return staffId;
        }

        public String getName() {
            return name;
        }

        // Abstract Method
        abstract void work();
    }

    // =========================
    // INHERITANCE + METHOD OVERRIDING
    // =========================
    static class Doctor extends Staff {

        private String specialization;

        public Doctor(int id, String name, String specialization) {
            super(id, name);
            this.specialization = specialization;
        }

        @Override
        void work() {
            System.out.println("Doctor treating patients");
        }

        public String getSpecialization() {
            return specialization;
        }
    }

    static class Nurse extends Staff {

        private String shift;

        public Nurse(int id, String name, String shift) {
            super(id, name);
            this.shift = shift;
        }

        @Override
        void work() {
            System.out.println("Nurse taking care of patients");
        }

        public String getShift() {
            return shift;
        }
    }

    // =========================
    // ENCAPSULATION
    // =========================
    static class Patient {

        private int p_id;
        private String p_name;
        private String mo_num;
        private String disease;
        private String admit_date;
        private String dis_date;

        public Patient(int p_id,
                       String p_name,
                       String mo_num,
                       String disease,
                       String admit_date) {

            this.p_id = p_id;
            this.p_name = p_name;
            this.mo_num = mo_num;
            this.disease = disease;
            this.admit_date = admit_date;
        }

        public int getP_id() {
            return p_id;
        }

        public String getP_name() {
            return p_name;
        }

        public String getDisease() {
            return disease;
        }

        public String getAdmit_date() {
            return admit_date;
        }

        public void setDis_date(String dis_date) {
            this.dis_date = dis_date;
        }

        public String getDis_date() {
            return dis_date;
        }
    }

    // =========================
    // WARD ROOM
    // =========================
    static class WardRoom {

        private String wardType;
        private int noOfBeds;
        private boolean icu;

        public WardRoom(String wardType, int noOfBeds, boolean icu) {
            this.wardType = wardType;
            this.noOfBeds = noOfBeds;
            this.icu = icu;
        }

        public String getWardType() {
            return wardType;
        }

        public int getNoOfBeds() {
            return noOfBeds;
        }

        public boolean isIcu() {
            return icu;
        }
    }

    // =========================
    // ADMIT CLASS
    // =========================
    static class Admit {

        private Patient patient;

        // ArrayList Used
        private ArrayList<Staff> assignedStaff = new ArrayList<>();

        private WardRoom ward;

        public Admit(Patient patient) {
            this.patient = patient;
        }

        // Assign Staff
        public void assignStaff(Staff s) {
            assignedStaff.add(s);
        }

        // Assign Ward
        public void assignWard(WardRoom ward) {
            this.ward = ward;
        }

        // Discharge Patient
        public void dischargePatient(String date) {
            patient.setDis_date(date);

            System.out.println("\nPatient Discharged Successfully");
            System.out.println("Discharge Date: " + date);
        }

        // Display Details
        public void showDetails() {

            System.out.println("\n===== Patient Details =====");
            System.out.println("Patient ID : " + patient.getP_id());
            System.out.println("Patient Name : " + patient.getP_name());
            System.out.println("Disease : " + patient.getDisease());

            System.out.println("\nAssigned Ward : "
                    + ward.getWardType());

            System.out.println("\nAssigned Staff:");

            for (Staff s : assignedStaff) {
                System.out.println("- " + s.getName());

                // Method Overriding Call
                s.work();
            }
        }
    }

    // =========================
    // INVENTORY
    // =========================
    static class Inventory {

        private HashMap<String, Integer> items = new HashMap<>();

        // Add Item
        public void addItem(String item, int qty) {

            items.put(item,
                    items.getOrDefault(item, 0) + qty);

            System.out.println(item + " added to inventory");
        }

        // Remove Used Inventory
        public void useItem(String item, int qty) {

            if (items.containsKey(item)) {

                int current = items.get(item);

                if (current >= qty) {

                    items.put(item, current - qty);

                    System.out.println(qty + " " + item
                            + " used");
                } else {
                    System.out.println("Not enough stock");
                }
            }
        }

        // Display Inventory
        public void showInventory() {

            System.out.println("\n===== Inventory =====");

            for (String key : items.keySet()) {
                System.out.println(key + " : "
                        + items.get(key));
            }
        }
    }

    // =========================
    // FINANCE
    // =========================
    static class Finance {

        private Patient patient;
        private double totalBill = 0;

        public Finance(Patient patient) {
            this.patient = patient;
        }

        // Add Bills
        public void addBill(double amount) {
            totalBill += amount;
        }

        // Display Bill
        public void showBill() {

            System.out.println("\n===== Bill Details =====");

            System.out.println("Patient : "
                    + patient.getP_name());

            System.out.println("Total Bill : ₹"
                    + totalBill);
        }
    }
}