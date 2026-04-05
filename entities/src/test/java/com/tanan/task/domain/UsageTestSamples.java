package com.tanan.task.domain;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class UsageTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + (2L * Integer.MAX_VALUE));
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + (2 * Short.MAX_VALUE));

    public static Usage getUsageSample1() {
        return new Usage().id(1L).apiCalls(1).tasksCreated(1).tasksCompleted(1).uniqueUsers(1);
    }

    public static Usage getUsageSample2() {
        return new Usage().id(2L).apiCalls(2).tasksCreated(2).tasksCompleted(2).uniqueUsers(2);
    }

    public static Usage getUsageRandomSampleGenerator() {
        return new Usage()
            .id(longCount.incrementAndGet())
            .apiCalls(intCount.incrementAndGet())
            .tasksCreated(intCount.incrementAndGet())
            .tasksCompleted(intCount.incrementAndGet())
            .uniqueUsers(intCount.incrementAndGet());
    }
}
