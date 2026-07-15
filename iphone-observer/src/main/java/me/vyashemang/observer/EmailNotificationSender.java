package me.vyashemang.observer;

import me.vyashemang.observable.IPhoneObservable;
import me.vyashemang.observable.IStockObservable;

public class EmailNotificationSender implements INotificationSender {

    private IStockObservable iPhoneObservable;

    public EmailNotificationSender(IPhoneObservable iPhoneObservable) {
        this.iPhoneObservable = iPhoneObservable;
    }

    @Override
    public void update() {
        // send email
        System.out.println("This is your email notification sender logic that stock " + iPhoneObservable.getStockCount() + " is available now!");
    }
}
