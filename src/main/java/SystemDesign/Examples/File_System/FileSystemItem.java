package SystemDesign.Examples.File_System;

public interface FileSystemItem {

    // list
    void ls(int indent);
    void openAll(int indent);
    int getSize();

    // change directory
    FileSystemItem cd(String name);
    String getName();
    boolean isFolder();

}
