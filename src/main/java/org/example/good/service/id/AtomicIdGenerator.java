package org.example.good.service.id;

import java.util.concurrent.atomic.AtomicLong;

public class AtomicIdGenerator implements IdGenerator {

    private final AtomicLong sequence;

    public AtomicIdGenerator(Long startValue) {
        this.sequence = new AtomicLong(startValue);
    }

    @Override
    public Long nextId() {
        return sequence.getAndIncrement();
    }
}
