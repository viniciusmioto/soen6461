package fs.impl;

import fs.IFileSystemItem;

public class ReadOnly extends FileDecorator {
    public ReadOnly(IFileSystemItem aFileSystemItem) {
        super(aFileSystemItem);
    }

    @Override
    public String getName() {
        return super.getName() + " [RO]";
    }
}
