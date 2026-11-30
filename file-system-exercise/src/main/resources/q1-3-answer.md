I chose the safe variant: addItem() is declared only in IFolder (a sub-interface of the Component, as with ITypeOfSort
extends ISort). Calling addItem() on a File is therefore a compile-time error. In the transparent variant it would
compile, and File would have to throw or ignore the call at run time, which violates ISP and LSP. The cost is
transparency: the client must know whether it holds an IFile or an IFolder, and code that only has an IFileSystemItem
needs instanceof or a cast to add children. I reduce that cost by having the Factory return IFolder directly.