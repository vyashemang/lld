package me.vyashemang.factory;

import me.vyashemang.core.*;
import me.vyashemang.enums.PostType;

public class PostFactory {
    public static Post createPost(PostType postType, User author, String content) {
        switch (postType){
            case TEXT:
                return new TextPost(author, content);
            case VIDEO:
                return new VideoPost(author, content);
            case IMAGE:
                return new ImagePost(author, content);
            default:
                throw new RuntimeException("Post type not allowed");
        }
    }
}
