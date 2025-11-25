package PERPUSTAKAAN;

public abstract class LibraryItem {
    protected String title;
    protected int year;
    protected boolean isBorrowed;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
        this.isBorrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    // method abstract yang harus diimplementasikan oleh turunan
    public abstract void showInfo();
}
