package me.vyashemang.publisher;

import me.vyashemang.message.Message;
import me.vyashemang.partition.Partition;
import me.vyashemang.topic.Topic;

import java.util.Random;

public class Publisher {
    private final String name;
    private final Random random = new Random();

    public Publisher(String name) {
        this.name = name;
    }

    public void publish(Topic topic, String content) {
        int partitionId = random.nextInt(topic.getPartitionList().size());
        Partition partition = topic.getPartition(partitionId);
        Message message = new Message(content);

        partition.addMessage(message);

        System.out.println("Timestamp: "+ System.currentTimeMillis() +
                " Publisher " + name + " published message to " + topic.getName() +
                " Partition " + partitionId);
    }
}
