package me.vyashemang.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.ToString;
import lombok.experimental.Accessors;
import me.vyashemang.enums.PaymentStatus;

@Data
@Accessors(chain = true)
@AllArgsConstructor
@ToString
public class PaymentInfo {
    private String id;
    private long amount;
    private PaymentStatus status;
}
