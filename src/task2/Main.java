package task2;

public class Main {
    public static void main(String[] args) {

        File file1 = new File("file1.txt", 100);
        File file2 = new File("file2.txt", 200);
        File file3 = new File("file3.txt", 300);

        Directory dir1 = new Directory("Documents");
        Directory dir2 = new Directory("Images");

        dir1.add(file1);
        dir1.add(file2);

        dir2.add(file3);

        Directory root = new Directory("Root");

        root.add(dir1);
        root.add(dir2);

        root.display();

        System.out.println("Общий размер: " + root.getSize());

        root.remove(dir1);

        System.out.println("\nПосле удаления папки Documents:");

        root.display();

        System.out.println("Общий размер: " + root.getSize());
    }
}
