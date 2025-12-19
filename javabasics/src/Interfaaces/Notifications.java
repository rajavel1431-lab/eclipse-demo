package Interfaaces;

// Interface
interface Notifications {
    public void sendMessages(String msg);    
}

// SMS class implementing Notifications
class SMS implements Notifications {
    @Override
    public void sendMessages(String msg) {
        System.out.println("SMS Notification:");
        System.out.println(msg);
    }
}

// Email class implementing Notifications
class Email implements Notifications {
    @Override
    public void sendMessages(String msg) {
        System.out.println("Email Notification:");
        System.out.println(msg);
    }
}


