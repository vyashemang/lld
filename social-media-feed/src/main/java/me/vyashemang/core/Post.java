package me.vyashemang.core;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;


public class Post {
    private Integer id;
    private User author;
    private String content;
    private Timestamp timestamp;
    private List<Like> likes;
    private List<Comment> comments;

    public Post(User author, String content) {
        this.author = author;
        this.content = content;
        this.timestamp = new Timestamp(System.currentTimeMillis());
        author.getPosts().add(this);
    }

    public void likePost(User user) {
        this.likes.add(new Like(user));
    }

    public void addComment(String comment) {
        this.comments.add(new Comment(comment));
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public List<Like> getLikes() {
        return likes;
    }

    public void setLikes(List<Like> likes) {
        this.likes = likes;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }
}
