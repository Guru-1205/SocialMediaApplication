package Model;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.UUID;

public class Comment implements Serializable {
    private static final long serialVersionUID = 1L;
    public String author;
    public String content;
    public Date commentedDate;
    public UUID commentId;
    public List<Comment> replies;
    public Comment(String author, String content) {
        this.author = author;
        this.content = content;
        this.commentedDate = new Date();
        this.commentId = UUID.randomUUID();
    }
}