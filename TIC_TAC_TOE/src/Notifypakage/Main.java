package NotifyPackage;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("WELCOME TO NOTIFICATION CENTRE");

        System.out.println("1. SMS");
        System.out.println("2. EMAIL");
        System.out.println("3. PUSH NOTIFICATION");

        System.out.println("Select notification channel:");

        int choice = input.nextInt();

        NotificationType type = NotificationType.values()[choice - 1];

        input.nextLine();

        System.out.println("Enter your message:");

        String message = input.nextLine();

        Notification notification = type.createNotification();

        NotificationCentre centre = new NotificationCentre();

        String result = centre.send(notification, message);

        System.out.println(result);

        input.close();
    }
}