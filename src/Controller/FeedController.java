package Controller;

import Model.Post;
import Model.User;
import Model.Comment;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class FeedController {
    static Scanner input = new Scanner(System.in);
    public static List<Post> displayPersonalisedFeed(User user){
        List<Post> fetchedPosts = fetchLatestPost(user.following);
        for(int i=0;i<fetchedPosts.size();i++){
            System.out.println((i+1)+fetchedPosts.get(i).toString());
        }
        return fetchedPosts;
    }

    public static void interactionOrchestrator(User user){
        List<Post> fetchedPosts = displayPersonalisedFeed(user);
        System.out.println("Enter the post number to create comment / like post / unlike post :");
        int n = input.nextInt();
        Post fetchedPost = fetchedPosts.get(n-1);
        System.out.println("Enter 1 for creating a new comment :");
        System.out.println("Enter 2 for liking the post :");
        System.out.println("Enter 3 for unliking the post :");
        int x = input.nextInt();
        input.nextLine();
        switch (x){
            case 1:
                createComment(user, fetchedPost);
                break;
            case 2:
                createLike(user, fetchedPost);
                break;
            case 3:
                removeLike(user, fetchedPost);
                break;
        }

    }

    public static void createComment(User user, Post post){
        System.out.println("Enter the comment content (if you dont want to comment then press Enter):");
        String content = input.nextLine();
        if(content.isEmpty()){
            return;
        }
        Comment comment = new Comment(user.getUsername(), content);
        post.comments.add(comment);
    }

    public static void createLike(User user, Post post){
        System.out.println("Do you want to like this post (YES/NO) :");
        String likable =  input.nextLine();
        if(likable.equals("NO")){
            return;
        }
        for(User u: post.likes){
            if(u.getUsername().equals(user.getUsername())){
                System.out.println("You have already liked this post");
                return;
            }
        }
        post.likes.add(user);
    }

    public static List<Post> fetchLatestPost(List<User> following){
        List<Post> posts = new ArrayList<>();
        for(User u: following){
            posts.addAll(u.posts);
        }
        Collections.sort(posts, (o1, o2) -> o1.postDate.after(o2.postDate) ? -1 : +1);
        if(posts.size()<5){
            return posts;
        }
        return posts.subList(0, 5);
    }

    public static void removeLike(User user, Post post){
        for(User u: post.likes){
            if(u.getUsername().equals(user.getUsername())){
                post.likes.remove(u);
                System.out.println("Unliked this post");
                return;
            }
        }
        System.out.println("You have not liked this post before!");
    }
}
