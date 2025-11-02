public class CentralizedQueue {
    private static CentralizedQueue instance;
    private int currentNumber;

    private CentralizedQueue() {
        currentNumber = 0;
    }

    public static CentralizedQueue getInstance() {
        if (instance == null) {
            instance = new CentralizedQueue();
        }
        return instance;
    }

    public int nextNumber() {
        currentNumber++;
        return currentNumber;
    }

    public int getCurrentNumber() {
        return currentNumber;
    }

    public void resetQueue(int newStart) {
        currentNumber = newStart;
        System.out.println("Queue has reset to: " + newStart);
    }
}
