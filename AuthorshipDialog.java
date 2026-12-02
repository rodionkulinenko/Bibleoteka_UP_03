import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class AuthorshipDialog extends JDialog {
    private JComboBox<Book> cbBook;
    private JComboBox<Author> cbAuthor;
    private boolean ok = false;

    public AuthorshipDialog(JFrame owner, List<Book> books, List<Author> authors) {
        super(owner, "Добавить авторство", true);
        setLayout(new BorderLayout(10, 10));

        cbBook = new JComboBox<>(books.toArray(new Book[0]));
        cbAuthor = new JComboBox<>(authors.toArray(new Author[0]));

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.setBorder(new EmptyBorder(15, 15, 15, 15));
        form.add(new JLabel("Книга:")); form.add(cbBook);
        form.add(new JLabel("Автор:")); form.add(cbAuthor);
        add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnOk = new JButton("OK"), btnCancel = new JButton("Отмена");
        btnOk.addActionListener(e -> { ok = true; dispose(); });
        btnCancel.addActionListener(e -> dispose());
        btns.add(btnOk); btns.add(btnCancel);
        add(btns, BorderLayout.SOUTH);

        pack(); setLocationRelativeTo(owner);
    }
    public boolean isOk() { return ok; }
    public Book getBook() { return (Book) cbBook.getSelectedItem(); }
    public Author getAuthor() { return (Author) cbAuthor.getSelectedItem(); }
}