package me.vyashemang.payment;

import me.vyashemang.enums.PaymentStatus;
import me.vyashemang.model.PaymentInfo;

import java.util.UUID;

public class CardPaymentStrategy implements PaymentStrategy{
    @Override
    public PaymentInfo pay(long amount) {
        System.out.println("PAID BY CARD");
        return new PaymentInfo(UUID.randomUUID().toString(), amount, PaymentStatus.SUCCESS);
    }
}
