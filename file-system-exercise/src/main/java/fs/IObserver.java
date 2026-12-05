package fs;

public interface IObserver {
    void update(String event, IFileSystemItem source);
}
