public class Issuance {
    private int idIssuance;
    private String bookTitle;
    private String sotrFam;
    private String readerFam;
    private String dateIssue;
    private String dateReturn;

    public Issuance(int idIssuance, String bookTitle, String sotrFam, String readerFam, String dateIssue, String dateReturn) {
        this.idIssuance = idIssuance;
        this.bookTitle = bookTitle;
        this.sotrFam = sotrFam;
        this.readerFam = readerFam;
        this.dateIssue = dateIssue;
        this.dateReturn = dateReturn;
    }
    public int getIdIssuance() { return idIssuance; }
    public String getBookTitle() { return bookTitle; }
    public String getSotrFam() { return sotrFam; }
    public String getReaderFam() { return readerFam; }
    public String getDateIssue() { return dateIssue; }
    public String getDateReturn() { return dateReturn; }
}