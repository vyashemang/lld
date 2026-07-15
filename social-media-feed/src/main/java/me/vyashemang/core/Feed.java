package me.vyashemang.core;

import me.vyashemang.strategy.FeedStrategy;

import java.util.List;

public class Feed {
    private FeedStrategy feedStrategy;

    public Feed(FeedStrategy feedStrategy) {
        this.feedStrategy = feedStrategy;
    }

    public List<Post> getFeed(User user) {
        return feedStrategy.getFeed(user);
    }
}
