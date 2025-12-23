package com.childrengreens.demo;

import com.childrengreens.distributedlock.annotation.DistributedLock;
import com.childrengreens.distributedlock.annotation.LockType;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @DistributedLock(
            key = "#orderId",
            prefix = "order",
            waitTime = 3,
            leaseTime = -1,
            lockType = LockType.FAIR
    )
    public String processOrder(String orderId) {
        return "locked-order:" + orderId;
    }
}
