package me.vyashemang.tasks;

import java.util.Optional;

public class RecurringTask extends ScheduledTask {
    private final long executionTime;
    private final long interval;

    public RecurringTask(ExecutionContext executionContext, long executionTime, long interval) {
        super(executionContext);
        this.executionTime = executionTime;
        this.interval = interval;
    }

    @Override
    boolean isRecurring() {
        return true;
    }

    @Override
    Optional<ScheduledTask> nextScheduledTask() {
        return Optional.of(new RecurringTask(executionContext, executionTime + interval, interval));
    }

    @Override
    Long getNextExecutionTime() {
        return executionTime;
    }
}
