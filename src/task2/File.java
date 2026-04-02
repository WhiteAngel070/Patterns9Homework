package task2;

class File implements FileSystemComponent {
    private String name;
    private int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public void display() {
        System.out.println("Файл: " + name + " (" + size + ")");
    }

    @Override
    public int getSize() {
        return size;
    }
}
