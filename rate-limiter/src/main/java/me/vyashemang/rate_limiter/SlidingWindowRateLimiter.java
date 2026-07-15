package me.vyashemang.rate_limiter;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SlidingWindowRateLimiter implements RateLimiter {

    private final int maxRequests;
    private final long windowSizeMillis;

    private final Map<String, Deque<Long>> requestCounts = new ConcurrentHashMap<>();

    public SlidingWindowRateLimiter(int maxRequests, long windowSizeMillis) {
        this.maxRequests = maxRequests;
        this.windowSizeMillis = windowSizeMillis;
    }

    @Override
    public synchronized boolean allowRequest(String userId) {
        long currentTime = System.currentTimeMillis();
        requestCounts.putIfAbsent(userId, new LinkedList<>());

        Deque<Long> timeStamps = requestCounts.get(userId);

        // remove old time stamps from the queue (out of window time stamps)
        while (!timeStamps.isEmpty() && currentTime - timeStamps.peek() >= windowSizeMillis) {
            timeStamps.pollFirst();
        }

        // check if the number of requests for the given user is still within the limit
        if (timeStamps.size() < maxRequests) {
            timeStamps.add(currentTime);
            return true;
        }

        return false;
    }
}
