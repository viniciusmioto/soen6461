package client;

import fs.IFileSystemItem;
import fs.IFolder;
import fs.IObserver;

public class SizeWatcher implements IObserver {
    private final int maxSize;
    private final IFolder observedFolder;

    public SizeWatcher(int maxSize, IFolder anObservedFolder) {
        this.maxSize = maxSize;
        this.observedFolder = anObservedFolder;
    }

    @Override
    public void update(String event, IFileSystemItem source) {
        int observedFolderSize = this.observedFolder.getSize();
        if (observedFolderSize > this.maxSize) {
            System.out.println("[Warning] " + this.observedFolder.getName() +
                    " exceeds the size limit: " + observedFolderSize + "/" + this.maxSize);
        }
    }
}
