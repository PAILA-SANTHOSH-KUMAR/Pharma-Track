package alerts;

import java.util.*;
import inventory.Drug;

public class ExpiryAlertManager {

    PriorityQueue<Drug> alertQueue =
            new PriorityQueue<>(Comparator.comparing(Drug::getExpiryDate));

    public void addDrugForAlert(Drug drug) {
        alertQueue.offer(drug);
    }

    public void displayAlerts() {

        if (alertQueue.isEmpty()) {
            System.out.println("No alerts.");
            return;
        }

        System.out.println("Drugs nearing expiry:");

        for (Drug d : alertQueue) {
            System.out.println(d);
        }
    }
}