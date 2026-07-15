package me.vyashemang;

import me.vyashemang.observable.IPhoneObservable;
import me.vyashemang.observable.IStockObservable;
import me.vyashemang.observer.EmailNotificationSender;
import me.vyashemang.observer.INotificationSender;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws InterruptedException {
        IStockObservable iphoneObservable = new IPhoneObservable();

        // create subscribers
        INotificationSender notificationSender1 = new EmailNotificationSender((IPhoneObservable) iphoneObservable);
        INotificationSender notificationSender2 = new EmailNotificationSender((IPhoneObservable) iphoneObservable);
        INotificationSender notificationSender3 = new EmailNotificationSender((IPhoneObservable) iphoneObservable);

        // subscribe to the product
        iphoneObservable.add(notificationSender1);
        iphoneObservable.add(notificationSender2);
        iphoneObservable.add(notificationSender3);

        // update the state
        iphoneObservable.setStockCount(3);
    }
}
