package proj2_c_del;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import kong.unirest.Unirest;

public class LibraryClient {

    private static ArrayList<Book> books = new ArrayList<>();
    private static ArrayList<Magazine> magazines = new ArrayList<>();
    private static ArrayList<User> users = new ArrayList<>();
    private static ArrayList<SuspendedUser> suspendedUsers = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);
    private static Gson gson = new Gson();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            System.out.println("\n=== BIBLIOTEK ===");
            System.out.println("1. Hämta data från server");
            System.out.println("2. Visa allt");

            System.out.println("3. Lägg till bok");
            System.out.println("4. Lägg till magazine");
            System.out.println("5. Lägg till user");

            System.out.println("6. Sök bok");
            System.out.println("7. Sök magazine");
            System.out.println("8. Sök user");

            System.out.println("9. Sortera böcker");
            System.out.println("10. Sortera magazine");
            System.out.println("11. Sortera user");

            System.out.println("12. Ta bort bok");
            System.out.println("13. Ta bort magazine");
            System.out.println("14. Ta bort user");

            System.out.println("15. Kontrollera lånerätt");

            System.out.println("16. Avsluta");

            String choice = scanner.nextLine();
            System.out.println("Du valde: " + choice);

            switch (choice) {

                case "1":
                    fetchAll();
                    break;

                case "2":
                    printAll();
                    break;

                case "3":
                    addBook();
                    break;

                case "4":
                    addMagazine();
                    break;

                case "5":
                    addUser();
                    break;

                case "6":
                    searchBook();
                    break;

                case "7":
                    searchMagazine();
                    break;

                case "8":
                    searchUser();
                    break;
                case "9":
                    sortBook();
                    break;
                case "10":
                    sortMagazines();
                    break;
                case "11":
                    sortUsers();
                    break;
                case "12":
                    deleteBook();
                    break;
                case "13":
                    deleteMagazine();
                    break;
                case "14":
                    deleteUser();
                    break;
                case "15":
                    checkBorrowing();
                    break;

                case "16":
                    running = false;
                    break;

                default:
                    System.out.println("Ogiltigt val");
                    break;
            }
        }
    }

    private static void fetchAll() {
        try {
            String booksJson = Unirest.get("http://10.151.168.5:3107/books").asString().getBody();
            Type bookType = new TypeToken<ArrayList<Book>>() {
            }.getType();
            books = gson.fromJson(booksJson, bookType);
            System.out.println(" " + books.size() + " böcker hämtade.");

            String magazinesJson = Unirest.get("http://10.151.168.5:3107/magazines").asString().getBody();
            Type magazineType = new TypeToken<ArrayList<Magazine>>() {
            }.getType();
            magazines = gson.fromJson(magazinesJson, magazineType);
            System.out.println(" " + magazines.size() + " tidningar hämtade.");

            String usersJson = Unirest.get("http://10.151.168.5:3107/users").asString().getBody();
            Type userType = new TypeToken<ArrayList<User>>() {
            }.getType();
            users = gson.fromJson(usersJson, userType);
            System.out.println(" " + users.size() + " användare hämtade.");

            String suspendedJson = Unirest.get("http://10.151.168.5:3107/suspended").asString().getBody();
            Type suspendedType = new TypeToken<ArrayList<SuspendedUser>>() {
            }.getType();
            suspendedUsers = gson.fromJson(suspendedJson, suspendedType);
            System.out.println(" " + suspendedUsers.size() + " avstängda hämtade.");
        } catch (Exception e) {
            System.out.println("❌ Fel vid hämtning: " + e.getMessage());
        }
    }

    private static void printAll() {
        System.out.println("\n BÖCKER ");
        for (Book b : books) {
            b.displayInfo();
        }
        System.out.println("\n TIDNINGAR ");
        for (Magazine m : magazines) {
            m.displayInfo();
        }
        System.out.println("\n USERS ");
        for (User u : users) {
            u.displayInfo();
        }
        System.out.println("\n AVSTÄNGDA ");
        for (SuspendedUser s : suspendedUsers) {
            s.displayInfo();
        }
    }

    private static void addBook() {
        try {
            System.out.print("Titel: ");
            String title = scanner.nextLine();
            System.out.print("Författare: ");
            String author = scanner.nextLine();
            System.out.print("Genre: ");
            String genre = scanner.nextLine();
            System.out.print("Sidor: ");
            int pages = Integer.parseInt(scanner.nextLine());
            books.add(new Book(String.valueOf(books.size() + 1), title, author, genre, pages, true));
            System.out.println("Bok tillagd!");
            System.out.println("Antal böcker nu: " + books.size());
        } catch (Exception e) {
            System.out.println("Fel input: " + e.getMessage());
        }
        

    }

    private static void addMagazine() {
        try {
            System.out.print("Titel: ");
            String title = scanner.nextLine();
            System.out.print("Nummer: ");
            int issueNumber = Integer.parseInt(scanner.nextLine());
            System.out.print("Kategori: ");
            String category = scanner.nextLine();
            System.out.print("Utgivningsår: ");
            int year = Integer.parseInt(scanner.nextLine());
            magazines.add(new Magazine(String.valueOf(magazines.size() + 1), title, issueNumber, category, year, true));
            System.out.println("Tidning tillagd!");
        } catch (Exception e) {
            System.out.println("Fel input");
        }
    }

    private static void addUser() {
        System.out.print("Namn: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        users.add(new User(String.valueOf(users.size() + 100), name, email));
        System.out.println("User tillagd!");
    }

    private static void searchBook() {
        System.out.println("Antal böcker i listan: " + books.size());
        System.out.print("Titel: ");
        String title = scanner.nextLine();

        for (Book b : books) {
            System.out.println("Jämför med: " + b.getTitle());
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.displayInfo();
                return;
            }
        }

        System.out.println("Ingen bok hittades");
        System.out.println("Tryck enter för att fortsätta...");
scanner.nextLine();
    }

    private static void searchMagazine() {
        System.out.print("Titel: ");
        String title = scanner.nextLine();

        for (Magazine m : magazines) {

            if (m.getTitle().equalsIgnoreCase(title)) {
                m.displayInfo();
                return;
            }
        }

        System.out.println("Ingen magazine hittades");
    }

    private static void searchUser() {
        System.out.print("Email: ");
        String email = scanner.nextLine();

        for (User u : users) {

            if (u.getEmail().equalsIgnoreCase(email)) {
                u.displayInfo();
                return;
            }
        }

        System.out.println("Ingen användare hittades");
    }

    private static void sortBook() {
        Collections.sort(books);
        System.out.println("Böcker sorterade!");
        for (Book b : books) {
            b.displayInfo();
        }
    }

    private static void sortMagazines() {
        Collections.sort(magazines);
        System.out.println("Tidningar sorterade!");
        for (Magazine m : magazines) {
            m.displayInfo();
        }
    }

    private static void sortUsers() {
        Collections.sort(users);
        System.out.println("Users sorterade!");
        for (User u : users) {
            u.displayInfo();
        }
    }

    private static void deleteBook() {
        System.out.print("Titel: ");
        String title = scanner.nextLine();
        Book removeBook = null;
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                removeBook = b;
            }
        }
        if (removeBook != null) {
            books.remove(removeBook);
            System.out.println("Bok borttagen!");
        } else {
            System.out.println("Ingen bok hittades");
        }
    }

    private static void deleteMagazine() {
        System.out.print("Titel: ");
        String title = scanner.nextLine();
        Magazine removeMagazine = null;
        for (Magazine m : magazines) {
            if (m.getTitle().equalsIgnoreCase(title)) {
                removeMagazine = m;
            }
        }
        if (removeMagazine != null) {
            magazines.remove(removeMagazine);
            System.out.println("Tidning borttagen!");
        } else {
            System.out.println("Ingen tidning hittades");
        }
    }

    private static void deleteUser() {
        System.out.print("Email: ");
        String email = scanner.nextLine();
        User removeUser = null;
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                removeUser = u;
            }
        }
        if (removeUser != null) {
            users.remove(removeUser);
            System.out.println("User borttagen!");
        } else {
            System.out.println("Ingen user hittades");
        }
    }

    private static void checkBorrowing() {
        System.out.print("Email: ");
        String email = scanner.nextLine();

        User foundUser = null;
        for (User u : users) {
            if (u.getEmail().equalsIgnoreCase(email)) {
                foundUser = u;
                break;
            }
        }

        if (foundUser == null) {
            System.out.println("Ingen användare hittades");
            return;
        }

        boolean isSuspended = false;
        for (SuspendedUser s : suspendedUsers) {
            if (s.getUserId().equals(foundUser.getId())) {
                isSuspended = true;
                break;
            }
        }

        if (isSuspended) {
            System.out.println(foundUser.getName() + " får INTE låna");
        } else {
            System.out.println(foundUser.getName() + " får låna");
        }
    }
}
