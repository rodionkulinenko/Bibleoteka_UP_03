public class Reader {
    private int idReader;
    private String fam;
    private String name;
    private String otchestvo;
    private String telefon;

    public Reader(int idReader, String fam, String name, String otchestvo, String telefon) {
        this.idReader = idReader;
        this.fam = fam;
        this.name = name;
        this.otchestvo = otchestvo;
        this.telefon = telefon;
    }
    public int getIdReader() { return idReader; }
    public String getFam() { return fam; }
    public String getName() { return name; }
    public String getOtchestvo() { return otchestvo; }
    public String getTelefon() { return telefon; }
    @Override public String toString() { return idReader + " — " + fam + " " + name; }
}