package Controller;

import Model.User;

import java.util.Scanner;
import Enum.Qualification;
import Enum.Gender;
import Enum.AccountType;
import Validator.UserValidator;

public class ProfileController {
    static Scanner input =  new Scanner(System.in);

    public static void profileOrchestrator(User user){
        System.out.println("Enter 1 for View Profile");
        System.out.println("Enter 2 for Edit Profile");
        System.out.println("Enter 3 for Change Password");
        System.out.println("Enter 4 for Follower/Following Count");
        System.out.println("Enter 5 for Posts Count");
        int x =  input.nextInt();
        input.nextLine();
        switch (x){
            case 1:
                viewProfile(user);
                break;
            case 2:
                editProfile(user);
                break;
            case 3:
                changePassword(user);
                break;
            case 4:
                viewFollowerFollowingCount(user);
                break;
            case 5:
                getPostCount(user);
                break;
        }
    }
    public static void viewProfile(User user){
        System.out.println(user.toString());
    }

    public static void editProfile(User user){
        ProfileController.viewProfile(user);
        System.out.println("Enter the Updated Fullname:");
        String fullname = input.nextLine();
        user.setFullName(fullname);
        System.out.println("Enter the Updated Gender: (MALE, FEMALE)");
        String gender = input.nextLine();
        user.setGender(Gender.valueOf(gender.toUpperCase()));
        System.out.println("Enter the Updated Email:");
        String email = input.nextLine();
        user.setEmail(email);
        System.out.println("Enter the Updated City:");
        String city = input.nextLine();
        user.setCity(city);
        System.out.println("Enter the Updated Bio:");
        String bio = input.nextLine();
        user.setBio(bio);
        System.out.println("Enter the Updated Qualification (SCHOOL, COLLEGE, WORK):");
        String qualification = input.nextLine();
        user.setQualification(Qualification.valueOf(qualification.toString()));
        System.out.println("Enter the Updated AccountType: (PUBLIC, PRIVATE)" );
        String accountType = input.nextLine();
        user.setAccountType(AccountType.valueOf(accountType.toUpperCase()));
    }

    public static void changePassword(User user){
        System.out.println("Enter New Password: ");
        String newPassword = input.nextLine();
        System.out.println("Re-enter New Password: ");
        String newPassword2 = input.nextLine();
        if(UserValidator.validatePassword(newPassword) != null){
            System.out.println("Weak Password");
            return;
        }
        if(newPassword.equals(newPassword2)){
            user.setPassword(newPassword);
            System.out.println("Password changed successfully");
        } else{
            System.out.println("Change password failed");
        }
    }
    public static void viewFollowerFollowingCount(User user){
        System.out.printf("Username - %s Follower Count - %d Following Count - %d",user.getUsername(), getFollowerCount(user),getFollowingCount(user));
    }
    public static int getFollowerCount(User user){
        return user.follower.size();
    }
    public static int getFollowingCount(User user){
        return user.following.size();
    }

    public static void getPostCount(User user){
        System.out.printf("Username - %s Post count - %d", user.getUsername(), user.posts.size());
    }

}
