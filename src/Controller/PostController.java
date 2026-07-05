package Controller;

import Model.Post;
import Model.User;

import java.util.Scanner;

public class PostController {
    static Scanner  input = new Scanner(System.in);

    public static void postOrchestrator(User user){
        System.out.println("Enter 1 for creating the post :");
        System.out.println("Enter 2 for viewing the "+user.getUsername()+ " post :");
        System.out.println("Enter 3 for deleting the post :");
        System.out.println("Enter 4 for editing the post :");
        int x = input.nextInt();
        input.nextLine();
        switch (x){
            case 1:
                createPost(user);
                break;
            case 2:
                viewOwnPost(user);
                break;
            case 3:
                deletePost(user);
                break;
            case 4:
                editPost(user);
                break;
        }
    }
    public static void createPost(User user){
        System.out.println("Enter Post Content: ");
        String content = input.nextLine();
        Post post = new Post(content, user.getUsername());
        user.posts.add(post);
    }

    public static void viewOwnPost(User user){
        for(int i =0;i<user.posts.size();i++){
            System.out.println((i+1)+user.posts.get(i).toString());
        }
    }

    public static void deletePost(User user){
        viewOwnPost(user);
        System.out.println("Enter the Post Number that needs to be deleted :");
        int x = input.nextInt();
        input.nextLine();
        System.out.println("Are you sure you want to delete this Post?");
        String y = input.nextLine();
        if(y.equals("yes")){
            user.posts.remove(x-1);
        }
    }

    public static void editPost(User user){
        viewOwnPost(user);
        System.out.println("Enter the Post Number that needs to be edited :");
        int x = input.nextInt();
        input.nextLine();
        Post p = user.posts.get(x-1);
        System.out.println("Enter the new post content :");
        String content = input.nextLine();
        p.content = content;
    }
}