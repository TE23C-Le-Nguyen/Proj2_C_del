package proj2_c_del;

public class SuspendedUser {

    private String id;
    private String userId;

    public SuspendedUser(String id, String userId) {
        this.id = id;
        this.userId = userId;
    }

    public String getId() {
        return id;
    }

    public String getUserId() {
        return userId;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", UserID: " + userId;
    }

    public void displayInfo() {
        System.out.println("AVSTÄNGD");
        System.out.println("ID: " + id);
        System.out.println("AnvändarID: " + userId);
        System.out.println("----------------------");
    }
}
