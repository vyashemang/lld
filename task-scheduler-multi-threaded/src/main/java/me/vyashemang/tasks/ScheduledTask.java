package me.vyashemang.tasks;

import java.util.Optional;

public abstract class ScheduledTask {
    public final ExecutionContext executionContext;

    public ScheduledTask(ExecutionContext executionContext) {
        this.executionContext = executionContext;
    }

    abstract boolean isRecurring();

    void execute() {
        executionContext.execute();
    }

    abstract Optional<ScheduledTask> nextScheduledTask();

    abstract Long getNextExecutionTime();
}

