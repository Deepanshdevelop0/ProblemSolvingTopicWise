package SystemDesign.Examples.File_System;

import java.util.ArrayList;
import java.util.List;

// Composite Structure
public class Folder implements FileSystemItem {

    private final String name;
    private final List<FileSystemItem> children;

    public Folder(String folderName) {
        if (folderName == null || folderName.isBlank()) {
            throw new IllegalArgumentException("Invalid folder params!");
        }
        this.name = folderName;
        this.children = new ArrayList<>();
    }

    public void add(FileSystemItem item) {
        if (item == null || item == this) {
            throw new IllegalArgumentException("Invalid file system item!");
        }
        children.add(item);
    }

    @Override
    public void ls(int indent) {
        String indentSpaces = " ".repeat(indent);

        for (FileSystemItem child : children) {
            if (child.isFolder()) {
                System.out.println(indentSpaces + "+ " + child.getName());
            } else {
                System.out.println(indentSpaces + child.getName());
            }
        }
    }

    @Override
    public void openAll(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + name);

        for (FileSystemItem child : children) {
            child.openAll(indent + 4);
        }
    }

    @Override
    public int getSize() {
        int total = 0;

        for (FileSystemItem child : children) {
            total += child.getSize();
        }

        return total;
    }

    @Override
    public FileSystemItem cd(String name) {
        for (FileSystemItem child : children) {
            if (child.isFolder() && child.getName().equals(name)) {
                return child;
            }
        }

        throw new IllegalArgumentException("Folder not found : " + name);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public boolean isFolder() {
        return true;
    }
}
