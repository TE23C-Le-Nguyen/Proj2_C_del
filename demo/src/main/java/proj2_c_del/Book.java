package proj2_c_del;

public class Book extends LibraryItem implements Comparable<Book>{
    private String author;
    private String genre;
    private int pages;


    public Book(String id, String title, String author, String genre, int pages, boolean isAvailable) {
        super(id, title, isAvailable);
        this.author = author;
        this.genre = genre;
        this.pages = pages;
    }
    public String getAuthor() {return author;}
    public String getTitle() {return title;}
    public int getPages() {return pages;}
    public String getGenre() { return genre; }


    @Override
    public int compareTo(Book other){
        return this.genre.compareTo(other.getGenre());
    }

    @Override
    public void displayInfo() {
        System.out.println("BOK");
        System.out.println("ID:" + id);
        System.out.println("Title:" + title);
        System.out.println("Författare:" + author);
        System.out.println("Genre:" + genre);
        System.out.println("Sidor:" + pages);
        System.out.println("Tillgänglig:" + (isAvailable ? "ja" : "nej"));
    }
        
    
}
