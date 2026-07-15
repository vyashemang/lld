package me.vyashemang.partition;

import lombok.Data;
import me.vyashemang.message.Message;
import me.vyashemang.subscriber.Subscriber;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Data
public class Partition {
    private int id;
    private List<Message> messageList;
    private Map<Subscriber, AtomicInteger> subscriberOffset;

    public Partition(int id) {
        this.id = id;
        messageList = Collections.synchronizedList(new ArrayList<>());
        subscriberOffset = new ConcurrentHashMap<>();
    }

    public synchronized void addMessage(Message message) {
        messageList.add(message);
    }

    public void registerSubscriber(Subscriber subscriber) {
        subscriberOffset.putIfAbsent(subscriber, new AtomicInteger(0));
    }

    public Message getNextMessageForSubscriber(Subscriber subscriber) {
        AtomicInteger offset = subscriberOffset.get(subscriber);
        int currentOffset = offset.get();

        if (currentOffset < messageList.size()) {
            offset.incrementAndGet();
            return messageList.get(currentOffset);
        }

        return null;
    }
}
