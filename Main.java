
public class Main {
    public static void main(String[] args) {
        Group g1 = new Group("Friends");

        g1.addMember("Harshan");
        g1.addMember("Arun");

        try {
            g1.sendMessage(new TextMessage("Harshan", "Hello"));
            g1.sendMessage(new PhotoMessage("Arun", "photo.jpg"));
            g1.sendMessage(new TextMessage("Kumar", "Hi"));
        } catch (NotMemberException e) {
            System.out.println(e.getMessage());
        }

        g1.printMessages();
    }
}