package Controller;

import Model.Post;
import Model.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FeedController {
    public static void displayPersonalisedFeed(User user){
        fetchLatestPost(user.following).forEach(post -> {
            System.out.println(post.author);
            System.out.println(post.content);
            System.out.println(post.postDate);
            System.out.println(post.likes.size());
            System.out.println(post.comments.size());
        });
    }

    public static List<Post> fetchLatestPost(List<User> following){
        List<Post> posts = new ArrayList<>();
        for(User u: following){
            posts.addAll(u.posts);
        }
        Collections.sort(posts, (o1, o2) -> o1.postDate.after(o2.postDate) ? -1 : +1);
        return posts.subList(0, 5);
    }
}
