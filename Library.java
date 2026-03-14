public class Library {
    int id;
    String name;
    String description;

    public Library(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }

    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Description: " + description);
    }

    public static void main(String[] args) {
        Library lib = new Library(1, "Central Library", "Books and Journals");
        lib.display();
    }
}