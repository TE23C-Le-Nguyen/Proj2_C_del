package proj2_c_del;

public class User implements Comparable<User> {

    private String id;
    private String name;
    private String email;

    public User(String id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public int compareTo(User other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return "ID: " + id +
               ", Namn: " + name +
               ", Email: " + email;
    }

    public void displayInfo() {
        System.out.println("ANVÄNDARE");
        System.out.println("ID: " + id);
        System.out.println("Namn: " + name);
        System.out.println("Email: " + email);
        System.out.println("----------------------");
    }
}