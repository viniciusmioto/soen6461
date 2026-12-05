package fs.impl;

import fs.IFileSystemItem;
import fs.IFileSystemItemIterator;
import fs.IFolder;
import fs.IObserver;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Folder extends AbstractFileSystemItem implements IFolder {
    private final List<IFileSystemItem> items;
    private final List<IObserver> observers;

    Folder(String name) {
        super(name);
        this.items = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    List<IFileSystemItem> getChildren() {
        return Collections.unmodifiableList(items);
    }

    @Override
    public void addItem(IFileSystemItem anItem) {
        this.items.add(anItem);
        this.notifyObservers("ADDED", anItem);
    }

    @Override
    public int getSize() {
        int totalSize = 0;
        for (IFileSystemItem item : this.items) {
            totalSize += item.getSize();
        }
        return totalSize;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "├── " + this.getName() + "/");
        for (IFileSystemItem item : this.items) {
            item.print(indent + "\t");
        }
    }

    @Override
    public IFileSystemItemIterator createIterator() {
        return new DepthFirstSearchItemIterator(this);
    }

    @Override
    public void attach(IObserver observer) {
        this.observers.add(observer);
    }

    @Override
    public void detach(IObserver observer) {
        this.observers.remove(observer);
    }

    @Override
    public void notifyObservers(String event, IFileSystemItem source) {
        for (IObserver observer : observers) {
            observer.update(event, source);
        }
    }

}
