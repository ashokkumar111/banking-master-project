package com.bank.account.service;

import lombok.RequiredArgsConstructor;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * <T>  it mean ye method kisi bhi data type return kr payega
 * T :- it is return type.
 * <p>
 * yaha per supplier use hoga jo ki ek function interface hai,
 * Java me mainly 4 type functional interface
 * 1. Consumer
 * 2. Predicate
 * 3. Function
 * 4. Supplier:- eska kaam hota hai kisi logic ko execute krna and uska result return
 * krna, mtlb esko input nhi dena hota hai. ye pura code execute krta hai, ye input
 * nhi leta sirf output deta hai
 **/

@Service
@RequiredArgsConstructor
public class DistributedLockService {
    private final RedissonClient redissonClient;

    public <T> T executeWithLock(String redisKey, Supplier<T> action) {
        RLock rLock = redissonClient.getLock(redisKey);
        try {
            boolean acquired = rLock.tryLock(5, 30, TimeUnit.SECONDS);
           // boolean acquired = rLock.tryLock(5, TimeUnit.SECONDS);
            if (!acquired) {
                throw new RuntimeException("Resource is busy");
            }
            return action.get();

        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Lock interrupted");
        } finally {
            if (rLock.isHeldByCurrentThread()) {
                rLock.unlock();
            }
        }
    }
}
