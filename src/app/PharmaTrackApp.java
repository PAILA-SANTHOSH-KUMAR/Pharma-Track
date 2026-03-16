package app;

import java.util.*;
import inventory.InventoryManager;
import prescription.PrescriptionManager;
import alerts.ExpiryAlertManager;
import undo.UndoManager;
import inventory.Drug;
import prescription.Prescription;

public class PharmaTrackApp {

    static Scanner sc = new Scanner(System.in);

    static InventoryManager inventoryManager = new InventoryManager();
    static PrescriptionManager prescriptionManager = new PrescriptionManager();
    static ExpiryAlertManager alertManager = new ExpiryAlertManager();
    static UndoManager undoManager = new UndoManager();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n---- PharmaTrack Menu ----");
            System.out.println("1. Add Drug");
            System.out.println("2. Search Drug");
            System.out.println("3. View Inventory");
            System.out.println("4. Add Prescription");
            System.out.println("5. Process Prescription");
            System.out.println("6. View Alerts");
            System.out.println("7. Undo Last Action");
            System.out.println("8. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> addDrug();
                case 2 -> searchDrug();
                case 3 -> inventoryManager.displayInventory();
                case 4 -> addPrescription();
                case 5 -> processPrescription();
                case 6 -> alertManager.displayAlerts();
                case 7 -> undoManager.undoLastAction();
                case 8 -> System.exit(0);
            }
        }
    }

    static void addDrug() {

        System.out.print("Drug Code: ");
        String code = sc.next();

        System.out.print("Name: ");
        String name = sc.next();

        System.out.print("Batch: ");
        String batch = sc.next();

        System.out.print("Expiry: ");
        String expiry = sc.next();

        System.out.print("Quantity: ");
        int qty;
        while (true) {
            qty = sc.nextInt();
            if (qty >= 0) {
                break;
            }
            System.out.println("Invalid quantity. Enter a positive number:");
        }

        System.out.print("Emergency (true/false): ");
        boolean emergency = sc.nextBoolean();

        Drug drug = new Drug(code, name, batch, expiry, qty, emergency);

        inventoryManager.addDrug(drug);
        alertManager.addDrugForAlert(drug);
        undoManager.saveState("Add Drug " + code);
    }

    static void searchDrug() {

        System.out.print("Enter Drug Code: ");
        String code = sc.next();

        Drug drug = inventoryManager.searchDrug(code);

        if (drug != null)
            System.out.println(drug);
        else
            System.out.println("Drug not found.");
    }

    static void addPrescription() {

        System.out.print("Prescription ID: ");
        String id = sc.next();

        System.out.print("Drug Code: ");
        String code = sc.next();

        System.out.print("Quantity: ");
        int qty;
        while (true) {
            qty = sc.nextInt();
            if (qty > 0) {
                break;
            }
            System.out.println("Enter a valid prescription quantity:");
        }

        Prescription p = new Prescription(id, code, qty);

        prescriptionManager.addPrescription(p);
        undoManager.saveState("Add Prescription " + id);
    }

    static void processPrescription() {

        Prescription p = prescriptionManager.processNextPrescription();

        if (p != null) {
            inventoryManager.updateStock(p.getDrugCode(), p.getQuantity());
            undoManager.saveState("Process Prescription");
        }
    }
}