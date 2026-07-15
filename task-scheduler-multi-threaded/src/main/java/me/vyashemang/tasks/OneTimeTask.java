package me.vyashemang.tasks;

import java.util.Optional;

public class OneTimeTask extends ScheduledTask {
    private final long executionTime;

    public OneTimeTask(ExecutionContext executionContext, long executionTime) {
        super(executionContext);
        this.executionTime = executionTime;
    }

    @Override
    boolean isRecurring() {
        return false;
    }

    @Override
    Optional<ScheduledTask> nextScheduledTask() {
        return Optional.empty();
    }

    @Override
    Long getNextExecutionTime() {
        return executionTime;
    }
}
