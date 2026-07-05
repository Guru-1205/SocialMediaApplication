package Controller;

import Model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static Controller.UserController.users;

public class FollowController {
    static Scanner  input = new Scanner(System.in);

    public static void followOrchestrator(User user) {
        System.out.println("Enter 1 for search the user by name :");
        System.out.println("Enter 2 for follow user :");
        System.out.println("Enter 3 for unfollow user :");
        System.out.println("Enter 4 for viewing following users :");
        System.out.println("Enter 5 for viewing followed users :");
        int x =  input.nextInt();
        input.nextLine();
        switch (x) {
                case 1:
                    searchUser();
                    break;
                case 2:
                    followUser(user);
                    break;
                case 3:
                    unfollowUser(user);
                    break;
                case 4:
                    viewFollowing(user);
                    break;
                case 5:
                    viewFollowers(user);
                    break;
        }
    }
    public static void searchUser(){
        System.out.println("Enter the username for searching :");
        String username = input.nextLine();
        fetchUsers(username).forEach(user -> {
            System.out.println(user.getUsername());
        });
    }

    public static List<User> fetchUsers(String username){
        List<User> fetchedUsers = new ArrayList<>();
        for(String u:users.keySet()){
            if(u.equals(username) || u.startsWith(username)) {
                fetchedUsers.add(users.get(u));
            }
        }
        return fetchedUsers;
    }

    public static void followUser(User user){
        System.out.println("Enter the username to follow :");
        String username = input.nextLine();
        int i=1;
        List<User> fetchedUsers = fetchUsers(username);
        for(User u:fetchedUsers){
            System.out.println(i+u.getUsername());
            i++;
        }
        System.out.println("Enter the number to follow from the displayed user list :");
        int x = input.nextInt();
        input.nextLine();
        User userb =  fetchedUsers.get(x-1);
        if(user.following.contains(userb)){
            System.out.println("You are already following");
            return;
        }
        if(userb.getUsername().equals(user.getUsername())){
            System.out.println("You cannot follow yourself");
            return;
        }
        user.following.add(userb);
        userb.follower.add(user);
    }

    public static void unfollowUser(User user){
        int i = 1;
        for(User u: user.following){
            System.out.println(i+u.getUsername());
            i++;
        }
        System.out.println("Enter the number to unfollow from the displayed user list :");
        int x = input.nextInt();
        input.nextLine();
        User userb =  user.following.get(x-1);
        user.following.remove(userb);
        userb.follower.remove(user);
    }

    public static void viewFollowers(User user){
        for(User u:user.follower){
            System.out.println(u.toString());
        }
    }

    public static void viewFollowing(User user){
        for(User u:user.following){
            System.out.println(u.toString());
        }
    }

}
