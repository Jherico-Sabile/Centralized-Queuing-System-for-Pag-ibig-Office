public class Main {
    public static void main(String[] args) {
        HelpDesk desk1 = new HelpDesk("Help Desk 1");
        HelpDesk desk2 = new HelpDesk("Help Desk 2");
        HelpDesk desk3 = new HelpDesk("Help Desk 3");

        desk1.serveNext();
        desk2.serveNext();
        desk3.serveNext();

        desk1.showCurrentNumber();

        desk2.resetQueue(1);

        desk3.serveNext();
        desk1.showCurrentNumber();
    }
}
