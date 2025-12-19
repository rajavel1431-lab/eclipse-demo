package Interfaaces;

//Main class to test
public class NotificationsUser {
	
 public static void main(String[] args) {
     Notifications sms = new SMS();
     Notifications email = new Email();

     sms.sendMessages("Hello via SMS!");
     email.sendMessages("Hello via Email!");
 }
}

