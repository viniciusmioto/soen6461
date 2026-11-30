package fs;

public interface IFolder extends IFileSystemItem {
    void addItem(IFileSystemItem anItem);

    IFileSystemItemIterator createIterator();
}
