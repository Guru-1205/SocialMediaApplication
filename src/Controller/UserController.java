package Controller;

import Model.User;
import Validator.UserValidator;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Scanner;
import Enum.AccountType;

public class UserController {
    static Scanner sc =  new Scanner(System.in);
    public static HashMap<String, User> users = new HashMap<>();

    static{
        loadUsers();
    }
    public static void loadUsers(){
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("src/File/Users.dat"));
            users = (HashMap<String, User>) ois.readObject();
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void saveUsers(){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/File/Users.dat"));
            oos.writeObject(users);
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static User registerUser(){
        System.out.println("Enter your username: ");
        String username = sc.nextLine();
        System.out.println("Enter your password: ");
        String password = sc.nextLine();
        System.out.println("Enter your email: ");
        String email = sc.nextLine();
        System.out.println("Enter your full name: ");
        String fullName = sc.nextLine();
        System.out.println("Enter the Account Type: (PUBLIC, PRIVATE)");
        String accountType = sc.nextLine();
        String message = UserValidator.validate(username, password, email, users);
        if(message != null) {
            System.out.println(message);
            return null;
        }
        User u = new User(username, password, email, fullName, AccountType.valueOf(accountType));
        users.put(username, u);
        saveUsers();
        return u;
    }

    public static User loginUser(){
        System.out.println("Enter your username: ");
        String username = sc.nextLine();
        System.out.println("Enter your password: ");
        String password = sc.nextLine();
        if(users.containsKey(username)){
            User u = users.get(username);
            if(u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    public static void logoutUser(){
        saveUsers();
    }
}
