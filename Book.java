public class Book {
    private int idBook;
    private String conditionBook;
    private String rack;
    private int pubYear;
    private String title;

    public Book(int idBook, String conditionBook, String rack, int pubYear, String title) {
        this.idBook = idBook;
        this.conditionBook = conditionBook;
        this.rack = rack;
        this.pubYear = pubYear;
        this.title = title;
    }

    public int getIdBook() { return idBook; }
    public String getConditionBook() { return conditionBook; }
    public String getRack() { return rack; }
    public int getPubYear() { return pubYear; }
    public String getTitle() { return title; }
    
    @Override 
    public String toString() { return idBook + " — " + title; }
}