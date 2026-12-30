abstract class Message {
    String sender;

    Message(String sender) {
        this.sender = sender;
    }

    abstract void send();
}

class TextMessage extends Message {
    String text;

    TextMessage(String sender, String text) {
        super(sender);
        this.text = text;
    }

    @Override
    void send() {
        System.out.println(sender + ": " + text);
    }
}

class PhotoMessage extends Message {
    String photo;

    PhotoMessage(String sender, String photo) {
        super(sender);
        this.photo = photo;
    }

    @Override
    void send() {
        System.out.println(sender + ": Photo - " + photo);
    }
}

class NotMemberException extends Exception {
    NotMemberException(String message) {
        super(message);
    }
}

class Group {
    String groupName;
    String[] members = new String[10];
    Message[] messages = new Message[100];

    int memberCount = 0;
    int messageCount = 0;

    Group(String groupName) {
        this.groupName = groupName;
    }

    void addMember(String name) {
        members[memberCount++] = name;
    }

    boolean isMember(String name) {
        for (int i = 0; i < memberCount; i++) {
            if (members[i].equals(name)) {
                return true;
            }
        }
        return false;
    }

    void sendMessage(Message message) throws NotMemberException {
        if (!isMember(message.sender)) {
            throw new NotMemberException(
                message.sender + " is not a group member"
            );
        }

        messages[messageCount++] = message;
    }

    void printMessages() {
        System.out.println("Group: " + groupName);

        for (int i = 0; i < messageCount; i++) {
            messages[i].send();
        }
    }
}
