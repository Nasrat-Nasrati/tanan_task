package com.tanan.task.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class BillingTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Billing getBillingSample1() {
        return new Billing().id(1L).apiCalls(1).activeUsers(1).totalTasks(1).creditsUsed(1);
    }

    public static Billing getBillingSample2() {
        return new Billing().id(2L).apiCalls(2).activeUsers(2).totalTasks(2).creditsUsed(2);
    }

    public static Billing getBillingRandomSampleGenerator() {
        return new Billing()
            .id(longCount.incrementAndGet())
            .apiCalls(intCount.incrementAndGet())
            .activeUsers(intCount.incrementAndGet())
            .totalTasks(intCount.incrementAndGet())
            .creditsUsed(intCount.incrementAndGet());
    }
}
