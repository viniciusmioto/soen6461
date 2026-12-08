package client;

import fs.*;
import fs.impl.Compressed;
import fs.impl.Factory;
import fs.impl.ReadOnly;

public class Client {
    static void main() {
        IFactory fileSystemFactory = Factory.getInstance();

        IFolder folderRoot = fileSystemFactory.createFolder("root");

        IFile fileA = fileSystemFactory.createFile("a.txt", 10);
        IFile fileB = fileSystemFactory.createFile("b.txt", 20);
        IFile fileC = fileSystemFactory.createFile("c.png", 70);
        IFile fileD = fileSystemFactory.createFile("d.md", 5);
        IFile fileE = fileSystemFactory.createFile("e.txt", 50);
        IFile fileF = fileSystemFactory.createFile("f.txt", 1);

        IFolder folderDocs = fileSystemFactory.createFolder("docs");

        IObserver logger = new Logger();
        folderDocs.attach(logger);

        IObserver sizeWatcher = new SizeWatcher(60, folderDocs);
        folderDocs.attach(sizeWatcher);

        IFolder folderImg = fileSystemFactory.createFolder("img");

        folderDocs.addItem(fileA);
        folderDocs.addItem(fileB);
        folderDocs.addItem(fileE);
        folderDocs.detach(logger);
        folderDocs.addItem(fileF);

        folderImg.addItem(fileC);

        folderRoot.addItem(folderDocs);
        folderRoot.addItem(folderImg);
        folderRoot.addItem(fileD);
        folderRoot.detach(logger);

        folderRoot.print();

        System.out.println("docs size: " + folderDocs.getSize());
        System.out.println("img size: " + folderImg.getSize());
        System.out.println("root size: " + folderRoot.getSize());

        System.out.println("--------------------------");

        IFileSystemItemIterator fileSystemIterator = folderRoot.createIterator();
        while (fileSystemIterator.hasNext()) {
            System.out.println(fileSystemIterator.next().getName());
        }

        System.out.println("--------------------------");

        IFileSystemItemIterator fileSystemIterator2 = folderDocs.createIterator();

        // cost of the safe variant
        IFileSystemItem fileSystemItem3 = fileSystemIterator2.next();
        if (fileSystemItem3 instanceof IFolder f) {
            IFileSystemItemIterator fileSystemItemIterator3 = f.createIterator();

            while (fileSystemItemIterator3.hasNext()) System.out.println(fileSystemItemIterator3.next().getName());
        }

        System.out.println("--------------------------");

        IFileSystemItem compressedC = new Compressed(fileC);
        System.out.println("Compressed " + compressedC.getName() + " (" + compressedC.getSize() + ")");

        IFileSystemItem readOnlyCompressedE = new ReadOnly(new Compressed(fileE));
        System.out.println(readOnlyCompressedE.getName());

    }
}
