package me.vyashemang.rate_limiter;

public interface RateLimiter {
    boolean allowRequest(String userId);
}
