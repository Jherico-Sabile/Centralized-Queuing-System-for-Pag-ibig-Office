public class HelpDesk {
    private String name;
    private CentralizedQueue queue;

    public HelpDesk(String name) {
        this.name = name;
        queue = CentralizedQueue.getInstance();
    }

    public void serveNext() {
        int next = queue.nextNumber();
        System.out.println(name + " is now serving number: " + next);
    }

    public void resetQueue(int newStart) {
        System.out.println(name + " requested a queue reset.");
        queue.resetQueue(newStart);
    }

    public void showCurrentNumber() {
        System.out.println("queued number: " + queue.getCurrentNumber());
    }
}
