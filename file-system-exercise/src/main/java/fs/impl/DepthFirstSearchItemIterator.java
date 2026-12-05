package fs.impl;

import fs.IFileSystemItem;
import fs.IFileSystemItemIterator;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

class DepthFirstSearchItemIterator implements IFileSystemItemIterator {
    private final Deque<IFileSystemItem> stack = new ArrayDeque<>();

    DepthFirstSearchItemIterator(IFileSystemItem start) {
        stack.push(start);
    }

    @Override
    public boolean hasNext() {
        return !stack.isEmpty();
    }

    @Override
    public IFileSystemItem next() {
        IFileSystemItem current = stack.pop();

        if (current instanceof Folder f) {
            List<IFileSystemItem> kids = f.getChildren();
            for (int i = kids.size() - 1; i >= 0; i--) {
                stack.push(kids.get(i));
            }
        }
        return current;
    }
}
