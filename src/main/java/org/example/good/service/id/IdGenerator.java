package org.example.good.service.id;

/**
 * Abstraction for ID generation so services do not own identity strategy.
 */
public interface IdGenerator {

    Long nextId();
}
