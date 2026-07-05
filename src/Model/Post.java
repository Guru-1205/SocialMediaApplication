package Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Post implements Serializable {
    private static final long serialVersionUID = 1L;
    public UUID postId;
    public String content;
    public String author;
    public Date postDate;
    public List<User> likes;
    public List<Comment> comments;

    public Post(String content, String author) {
        this.content = content;
        this.author = author;
        this.postDate = new Date();
        this.postId = UUID.randomUUID();
        this.likes = new ArrayList<>();
        this.comments = new ArrayList<>();
    }

    @Override
    public String toString(){
        return "Post Author :"+ this.author+" Post Date :"+this.postDate+" Content :"+this.content+" Likes Count :"+this.likes.size()+" Comment Count :"+this.comments.size();
    }
}
