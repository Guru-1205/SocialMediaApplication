import Controller.*;
import Model.User;

import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        while(true) {
            System.out.println("Welcome to the Social Media Application");
            System.out.println("Enter 1 for User Registration");
            System.out.println("Enter 2 for User Login");
            System.out.println("Enter 3 for exiting the application");
            int x = input.nextInt();
            input.nextLine();
            User u = null;

            switch (x) {
                case 1:
                    u = UserController.registerUser();
                    break;
                case 2:
                    u = UserController.loginUser();
                    break;
                case 3:
                    System.out.println("Good Bye!");
                    return;
                default:
                    System.out.println("Wrong input");
                    break;
            }
            if (u != null) {
                menu(u);
            } else {
                System.out.println("Something went wrong during login or registration");
            }
        }

    }
    public static void menu(User user){
        while(true){
            System.out.println("Enter 1 for Profile Management");
            System.out.println("Enter 2 for Post Management");
            System.out.println("Enter 3 for Follow System");
            System.out.println("Enter 4 for Displaying the Personalised Feed and to make comment/like");
            System.out.println("Enter 5 for logout");
            int x = input.nextInt();
            input.nextLine();
            switch (x){
                case 1:
                    ProfileController.profileOrchestrator(user);
                    break;
                case 2:
                    PostController.postOrchestrator(user);
                    break;
                case 3:
                    FollowController.followOrchestrator(user);
                    break;
                case 4:
                    FeedController.interactionOrchestrator(user);
                    break;
                case 5:
                    UserController.logoutUser();
                    return;
            }
        }
    }
}
