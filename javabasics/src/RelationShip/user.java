package RelationShip;
import java.util.Scanner;

public class user {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        Mobile m1 = new Mobile("samsung", 1200, "red");
        sim s1 = new sim("vi", "4g", 12);

        boolean option = true;
        do {
            System.out.println("press 1 for mobiledetails");
            System.out.println("press 2 for addsim");
            System.out.println("press 3 for removesim");
            System.out.println("press 4 for exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    m1.detailsofmobile();
                    break;

                case 2:
                    m1.addsim(s1);
                    break;

                case 3:
                    m1.removesim();
                    break;

                case 4:
                    option = false;
                    break;

                default:
                    System.out.println("invalid input");
            }

        } while (option);

        System.out.println("thank you");
    }
}
