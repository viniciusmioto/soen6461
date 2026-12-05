package fs.impl;

import fs.IFile;

class File extends AbstractFileSystemItem implements IFile {
    private final int size;

    File(String name, int size) {
        super(name);
        this.size = size;
    }

    @Override
    public int getSize() {
        return this.size;
    }

    @Override
    public void print(String indent) {
        System.out.println(indent + "├── " + this.getName() + "\t(" + this.getSize() + " kb)");
    }
}
