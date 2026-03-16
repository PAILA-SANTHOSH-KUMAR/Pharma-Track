package prescription;

import java.util.*;

public class PrescriptionManager {

    Queue<Prescription> queue = new LinkedList<>();

    public void addPrescription(Prescription p) {
        queue.offer(p);
        System.out.println("Prescription added to queue.");
    }

    public Prescription processNextPrescription() {

    	if (queue.isEmpty()) {
            System.out.println("No prescriptions pending.");
            return null;
        }

        return queue.poll();
    }

    public void viewPendingPrescriptions() {

        if (queue.isEmpty()) {
            System.out.println("No pending prescriptions.");
            return;
        }

        for (Prescription p : queue) {
            System.out.println(p);
        }
    }
}