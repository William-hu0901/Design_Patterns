package org.daodao.patterns.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * Command Pattern Implementation
 * Encapsulates a request as an object, thereby allowing for parameterization of clients with queues, requests, and operations.
 * In financial systems, it's useful for transaction processing, audit trails, and undo/redo functionality.
 */
public interface Command {
    void execute();
    void undo();
}