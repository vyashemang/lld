package me.vyashemang.subscriber;

import lombok.Data;
import me.vyashemang.message.Message;
import me.vyashemang.partition.Partition;
import me.vyashemang.topic.Topic;


@Data
public class Subscriber {
    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    public void subscribe(Topic topic) {
        for (Partition partition : topic.getPartitionList()) {
            partition.registerSubscriber(this);
            new Thread(() -> consumerMessage(partition)).start();;
        }
    }

    public void consumerMessage(Partition partition) {
        while (true) {
            Message message = partition.getNextMessageForSubscriber(this);
            if (message != null) {
                processMessage(message);
            }
        }
    }

    public void processMessage(Message message) {
        System.out.println("Timestamp:" + System.currentTimeMillis() +
                " Subscriber " + name + " consumed message: " + message.getContent());
    }
}
