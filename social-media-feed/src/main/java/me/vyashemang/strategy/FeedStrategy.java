package me.vyashemang.strategy;

import me.vyashemang.core.Post;
import me.vyashemang.core.User;

import java.util.List;

public interface FeedStrategy {
    List<Post> getFeed(User user);
}
