import java.sql.Date;

public class Author {
    private int idAuthor;
    private String name;
    private String fam;
    private String otchestvo;
    private Date dateBirth;

    public Author(int idAuthor, String name, String fam, String otchestvo, Date dateBirth) {
        this.idAuthor = idAuthor;
        this.name = name;
        this.fam = fam;
        this.otchestvo = otchestvo;
        this.dateBirth = dateBirth;
    }
    public int getIdAuthor() { return idAuthor; }
    public String getName() { return name; }
    public String getFam() { return fam; }
    public String getOtchestvo() { return otchestvo; }
    public Date getDateBirth() { return dateBirth; }
}