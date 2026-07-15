package me.vyashemang.core;

import me.vyashemang.enums.PostType;
import me.vyashemang.factory.PostFactory;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private List<Post> posts;
    private List<User> following;
    private List<User> followers;

    public User(String username) {
        this.username = username;
        this.followers = new ArrayList<>();
        this.following = new ArrayList<>();
    }

    public Post createPost(String content, PostType postType) {
        return PostFactory.createPost(postType, this, content);
    }

    public void follow(User followingUser) {
        this.following.add(followingUser);
        followingUser.followers.add(this);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public void setPosts(List<Post> posts) {
        this.posts = posts;
    }

    public List<User> getFollowing() {
        return following;
    }

    public void setFollowing(List<User> following) {
        this.following = following;
    }

    public List<User> getFollowers() {
        return followers;
    }

    public void setFollowers(List<User> followers) {
        this.followers = followers;
    }
}
