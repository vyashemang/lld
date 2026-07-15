package me.vyashemang.strategy;

import me.vyashemang.core.Post;
import me.vyashemang.core.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecentFeedStrategy implements FeedStrategy {
    @Override
    public List<Post> getFeed(User user) {
        List<Post> posts = new ArrayList<>();

        for (User followingUser : user.getFollowing()) {
            posts.addAll(followingUser.getPosts());
        }

        posts.sort((a, b) -> b.getTimestamp().compareTo(a.getTimestamp()));

        return posts;
    }
}
