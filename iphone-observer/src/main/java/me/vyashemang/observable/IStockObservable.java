package me.vyashemang.observable;

import me.vyashemang.observer.INotificationSender;

public interface IStockObservable {
    void add(INotificationSender observer);

    void remove(INotificationSender observer);

    void notifySubscribers();

    void setStockCount(int newStockAdded);

    int getStockCount();
}
