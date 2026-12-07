package SystemDesign.Examples.File_System;

public class File implements FileSystemItem {

    private final String name;
    private final int size;

    public File(String fileName, int fileSize) {
        if (fileName == null || fileName.isBlank() || fileSize < 0) {
            throw new IllegalArgumentException("Invalid file params!");
        }

        this.name = fileName;
        this.size = fileSize;
    }

    @Override
    public void ls(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + name);
    }

    @Override
    public void openAll(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + this.name);
    }

    @Override
    public int getSize() {
        return this.size;
    }

    @Override
    public FileSystemItem cd(String name) {
        return null;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public boolean isFolder() {
        return false;
    }
}
