package fs;

public interface IFileSystemItemIterator {
    boolean hasNext();

    IFileSystemItem next();
}
