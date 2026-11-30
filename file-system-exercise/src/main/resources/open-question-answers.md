## Q1.3

I chose the safe variant: addItem() is declared only in IFolder (a sub-interface of the Component, as with ITypeOfSort
extends ISort). Calling addItem() on a File is therefore a compile-time error.
In the transparent variant it would compile, and File would have to throw or ignore the call at run time, which violates
ISP and LSP.
The cost is transparency: the client must know whether it holds an IFile or an IFolder, and code that only has an
IFileSystemItem needs instanceof or a cast to add children. I reduce that cost by having the Factory return IFolder
directly.

## Q2.3

The traversal belongs in an iterator because of the Single Responsibility Principle: Folder changes when the way folders
manage their items changes, while DepthFirstSearchItemIterator changes when the visiting order changes.

Putting it in the client instead would break encapsulation (information hiding): the client would have to know the
tree's internal structure, check types, write the recursion, and access the children list, which it could modify (e.g.,
clear()).

The iterator adds one level of indirection between the client and the folder's internal collection. The client depends
only on the IFileSystemItemIterator interface, so we can change how Folder stores its items without changing the client.
Only the library code that reads the items may need updating.