package inventory;

public class Drug {

    String drugCode;
    String name;
    String batchNumber;
    String expiryDate;
    int quantity;
    boolean isEmergency;

    public Drug(String drugCode, String name, String batchNumber,
                String expiryDate, int quantity, boolean isEmergency) {

        this.drugCode = drugCode;
        this.name = name;
        this.batchNumber = batchNumber;
        this.expiryDate = expiryDate;
        this.quantity = quantity;
        this.isEmergency = isEmergency;
    }

    public String getDrugCode() {
        return drugCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String toString() {
        return drugCode + " | " + name + " | Batch: " + batchNumber +
                " | Expiry: " + expiryDate + " | Qty: " + quantity +
                " | Emergency: " + isEmergency;
    }
    public String getExpiryDate() {
        return expiryDate;
    }
}