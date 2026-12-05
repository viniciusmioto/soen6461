package client;

import fs.IFileSystemItem;
import fs.IObserver;

public class Logger implements IObserver {
    @Override
    public void update(String event, IFileSystemItem source) {
        System.out.println("[LOG] " + event + " " + source.getName());
    }
}
