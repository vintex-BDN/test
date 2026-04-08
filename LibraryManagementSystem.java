/*

    Tahmid ALi
    ID : 241-115-193
    Sec : D
*/






public class LibraryManagementSystem {
    public static void main(String[] args) {
        System.out.println("=== Library Management System Test ===\n");

        Book book1 = new Book("B092", "One Piece", "Eiichiro Oda", 1997, "Shounen");
        Journal journal1 = new Journal("J531", "Nature", "Magdalena Skipper", 2023, 615);
        DVD dvd1 = new DVD("D183", "Se7en", "David Fincher", 1995, 127);

        LibraryItem[] libraryInventory = {book1, journal1, dvd1};

        for (LibraryItem item : libraryInventory) {
            item.checkoutItem();
            
            System.out.println("Status of " + item.getItemId() + ": " + (item.isAvailable() ? "Available" : "Checked Out"));
            System.out.println("-----------------------------");
        }

        System.out.println("\n--- Attempting to checkout 'Inception' again ---");
        dvd1.checkoutItem();
    }
}

class LibraryItem {
    private String itemId;
    private String title;
    private String author;
    private int publicationYear;
    private boolean isAvailable;

    public LibraryItem(String itemId, String title, String author, int publicationYear) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.isAvailable = true;
    }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }

    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public void checkoutItem() {
        if (isAvailable) {
            this.isAvailable = false;
            System.out.println("Item " + title + " has been checked out.");
        } else {
            System.out.println("Item " + title + " is currently unavailable.");
        }
    }
}

class Book extends LibraryItem {
    private String genre;

    public Book(String itemId, String title, String author, int publicationYear, String genre) {
        super(itemId, title, author, publicationYear);
        this.genre = genre;
    }

    public String getGenre() { return genre; }

    @Override
    public void checkoutItem() {
        if (isAvailable()) {
            setAvailable(false);
            System.out.println("BOOK CHECKOUT: '" + getTitle() + "' (" + genre + ") due back in 21 days.");
        } else {
            System.out.println("Book '" + getTitle() + "' is not available.");
        }
    }
}

class Journal extends LibraryItem {
    private int volumeNumber;

    public Journal(String itemId, String title, String editor, int publicationYear, int volumeNumber) {
        super(itemId, title, editor, publicationYear);
        this.volumeNumber = volumeNumber;
    }

    public int getVolumeNumber() { return volumeNumber; }

    @Override
    public void checkoutItem() {
        if (isAvailable()) {
            setAvailable(false);
            System.out.println("JOURNAL CHECKOUT: '" + getTitle() + "' Vol. " + volumeNumber + " due back in 3 days.");
        } else {
            System.out.println("Journal '" + getTitle() + "' is not available.");
        }
    }
}

class DVD extends LibraryItem {
    private int durationMinutes;

    public DVD(String itemId, String title, String director, int publicationYear, int durationMinutes) {
        super(itemId, title, director, publicationYear);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() { return durationMinutes; }

    @Override
    public void checkoutItem() {
        if (isAvailable()) {
            setAvailable(false);
            System.out.println("DVD CHECKOUT: '" + getTitle() + "' (" + durationMinutes + " mins) due back in 7 days.");
        } else {
            System.out.println("DVD '" + getTitle() + "' is not available.");
        }
    }
}