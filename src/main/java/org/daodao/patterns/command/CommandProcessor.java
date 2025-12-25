package org.daodao.patterns.command;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class CommandProcessor {
    private static final Logger logger = LoggerFactory.getLogger(CommandProcessor.class);
    private List<Command> commandHistory;
    private int currentCommandIndex;

    public CommandProcessor() {
        this.commandHistory = new ArrayList<>();
        this.currentCommandIndex = -1;
        logger.info("Command processor initialized");
    }

    public void executeCommand(Command command) {
        logger.info("Processing command execution");
        
        // If we're not at the end of the command history, truncate it
        if (currentCommandIndex < commandHistory.size() - 1) {
            commandHistory.subList(currentCommandIndex + 1, commandHistory.size()).clear();
        }
        
        command.execute();
        commandHistory.add(command);
        currentCommandIndex++;
        
        logger.info("Command executed and added to history - History size: {}", commandHistory.size());
    }

    public void undo() {
        if (currentCommandIndex >= 0) {
            Command command = commandHistory.get(currentCommandIndex);
            logger.info("Undoing command - Index: {}", currentCommandIndex);
            
            command.undo();
            currentCommandIndex--;
            
            logger.info("Command undone - Current index: {}", currentCommandIndex);
        } else {
            logger.warn("No commands to undo");
        }
    }

    public void redo() {
        if (currentCommandIndex < commandHistory.size() - 1) {
            currentCommandIndex++;
            Command command = commandHistory.get(currentCommandIndex);
            logger.info("Redoing command - Index: {}", currentCommandIndex);
            
            command.execute();
            
            logger.info("Command redone - Current index: {}", currentCommandIndex);
        } else {
            logger.warn("No commands to redo");
        }
    }

    public int getHistorySize() {
        return commandHistory.size();
    }

    public int getCurrentIndex() {
        return currentCommandIndex;
    }
}