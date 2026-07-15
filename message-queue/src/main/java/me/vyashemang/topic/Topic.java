package me.vyashemang.topic;

import lombok.Data;
import me.vyashemang.partition.Partition;

import java.util.ArrayList;
import java.util.List;

@Data
public class Topic {
    private String name;
    private List<Partition> partitionList;

    public Topic(String name, int partitionCount) {
        this.name = name;
        this.partitionList = new ArrayList<>();
        for (int i = 0; i < partitionCount; i++) {
            partitionList.add(new Partition(i));
        }
    }

    public Partition getPartition(int partitionId) {
        return partitionList.get(partitionId);
    }


}
