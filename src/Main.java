import Controller.PostController;
import Controller.ProfileController;
import Controller.UserController;
import Model.User;

import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {

        System.out.println("Welcome to the Social Media Application");
        System.out.println("Enter 1 for User Registration");
        System.out.println("Enter 2 for User Login");
        int x = input.nextInt();
        User u = null;
        switch (x) {
            case 1:
                u = UserController.registerUser();
                break;
            case 2:
                u = UserController.loginUser();
                break;
            default:
                System.out.println("Wrong input");
                break;
        }
        if(u!=null){
            menu(u);
        } else{
            System.out.println("Something went wrong during login or registration");
        }

    }
    public static void menu(User user){
        System.out.println("Enter 1 for Profile Management");
        System.out.println("Enter 2 for Post Management");
        System.out.println("Enter 3 for Follow System");
        int x = input.nextInt();
        switch (x){
            case 1:
                ProfileController.profileOrchestrator(user);
                break;
            case 2:
                PostController.postOrchestrator(user);
                break;
            case 3:


        }
    }
}
