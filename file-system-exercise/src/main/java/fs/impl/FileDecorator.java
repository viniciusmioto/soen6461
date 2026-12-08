package fs.impl;

import fs.IFileSystemItem;

public abstract class FileDecorator implements IFileSystemItem {
    private final IFileSystemItem decoratedFile;

    protected FileDecorator(IFileSystemItem decoratedFile) {
        this.decoratedFile = decoratedFile;
    }

    @Override
    public int getSize() {
        return this.decoratedFile.getSize();
    }

    @Override
    public String getName() {
        return this.decoratedFile.getName();
    }

    @Override
    public void print(String indent) {
        this.decoratedFile.print(indent);
    }
}
