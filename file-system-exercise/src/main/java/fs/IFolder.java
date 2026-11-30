package fs;

import java.util.List;

public interface IFolder extends IFileSystemItem {
    void addItem(IFileSystemItem anItem);

    List<IFileSystemItem> getChildren();
}
