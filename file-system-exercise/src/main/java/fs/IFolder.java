package fs;

public interface IFolder extends IFileSystemItem, ISubject {
    void addItem(IFileSystemItem anItem);

    IFileSystemItemIterator createIterator();
}
