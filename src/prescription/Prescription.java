package prescription;

public class Prescription {

    String prescriptionId;
    String drugCode;
    int quantity;

    public Prescription(String prescriptionId, String drugCode, int quantity) {
        this.prescriptionId = prescriptionId;
        this.drugCode = drugCode;
        this.quantity = quantity;
    }

    public String getDrugCode() {
        return drugCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public String toString() {
        return "Prescription ID: " + prescriptionId +
                " Drug: " + drugCode +
                " Qty: " + quantity;
    }
}