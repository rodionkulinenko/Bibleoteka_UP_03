public class Authorship {
    private int idAuthorship;
    private String bookTitle;
    private String authorFam;

    public Authorship(int idAuthorship, String bookTitle, String authorFam) {
        this.idAuthorship = idAuthorship;
        this.bookTitle = bookTitle;
        this.authorFam = authorFam;
    }
    public int getIdAuthorship() { return idAuthorship; }
    public String getBookTitle() { return bookTitle; }
    public String getAuthorFam() { return authorFam; }
}