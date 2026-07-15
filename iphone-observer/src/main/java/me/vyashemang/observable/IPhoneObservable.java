package me.vyashemang.observable;

import me.vyashemang.observer.INotificationSender;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class IPhoneObservable implements IStockObservable {

    List<INotificationSender> subcriberList = new ArrayList<>();
    AtomicInteger stock = new AtomicInteger(0);

    @Override
    public synchronized void add(INotificationSender observer) {
        subcriberList.add(observer);
    }

    @Override
    public synchronized void remove(INotificationSender observer) {
        subcriberList.remove(observer);
    }

    @Override
    public synchronized void notifySubscribers() {
        subcriberList.forEach(INotificationSender::update);
    }

    @Override
    public synchronized void setStockCount(int newStockAdded) {
        stock.addAndGet(newStockAdded);
        notifySubscribers();
    }

    @Override
    public synchronized int getStockCount() {
        return stock.get();
    }
}
