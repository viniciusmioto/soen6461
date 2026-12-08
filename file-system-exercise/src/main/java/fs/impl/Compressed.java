package fs.impl;

import fs.IFileSystemItem;

public class Compressed extends FileDecorator {
    public Compressed(IFileSystemItem aFileSytemItem) {
        super(aFileSytemItem);
    }

    @Override
    public int getSize() {
        return super.getSize() / 2;
    }
}
