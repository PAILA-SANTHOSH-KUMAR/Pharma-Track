package inventory;

import java.util.*;

public class InventoryManager {

    HashMap<String, Drug> inventory = new HashMap<>();

    public void addDrug(Drug drug) {
        inventory.put(drug.getDrugCode(), drug);
        System.out.println("Drug added successfully.");
    }

    public Drug searchDrug(String code) {
        return inventory.get(code);
    }

    public void updateStock(String code, int qty) {

        Drug drug = inventory.get(code);

        if (drug == null) {
            System.out.println("Drug not found.");
            return;
        }

        if (drug.getQuantity() < qty) {
            System.out.println("Insufficient stock. Available: " + drug.getQuantity());
            return;
        }

        drug.setQuantity(drug.getQuantity() - qty);
        System.out.println("Stock updated.");
    }

    public void displayInventory() {

        if (inventory.isEmpty()) {
            System.out.println("Inventory empty.");
            return;
        }

        for (Drug d : inventory.values()) {
            System.out.println(d);
        }
    }
}