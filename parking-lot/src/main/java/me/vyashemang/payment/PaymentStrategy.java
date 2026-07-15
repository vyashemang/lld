package me.vyashemang.payment;

import me.vyashemang.model.PaymentInfo;
import me.vyashemang.model.Ticket;

public interface PaymentStrategy {
    PaymentInfo pay(long amount);
}
