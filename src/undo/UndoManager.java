package undo;

import java.util.*;

public class UndoManager {

    Stack<String> undoStack = new Stack<>();

    public void saveState(String action) {
        undoStack.push(action);
    }

    public void undoLastAction() {

        if (undoStack.isEmpty()) {
            System.out.println("No actions to undo.");
            return;
        }

        System.out.println("Undo: " + undoStack.pop());
    }

    public boolean isUndoAvailable() {
        return !undoStack.isEmpty();
    }
}