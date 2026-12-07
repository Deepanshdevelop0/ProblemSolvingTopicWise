package SystemDesign.Examples.File_System;

public class Client {

    public static void main(String[] args) {

        Folder root = new Folder("root");
        root.add(new File("file1.txt", 1));
        root.add(new File("file2.txt", 1));

        Folder user = new Folder("User");
        user.add(new Folder("docs"));
        user.add(new Folder("downloads"));

        Folder docs = (Folder) user.cd("docs");
        docs.add(new File("resume.pdf", 1));

        Folder downloads = (Folder) user.cd("downloads");
        downloads.add(new File("download.txt", 1));

        // could have caused StackOverFlow Exception
        try {
            root.add(root);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        root.add(user);

        // ops

        System.out.println("root ls : ");
        root.ls(1);
        System.out.println("-------- \n");

        System.out.println("root open all : ");
        root.openAll(1);
        System.out.println("-------- \n");

        System.out.println("root size : ");
        System.out.println(root.getSize());
        System.out.println("-------- \n");

    }

}
