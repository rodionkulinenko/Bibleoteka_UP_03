import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class IssueDialog extends JDialog {
    private JComboBox<Book> cbBook;
    private JComboBox<Sotr> cbSotr;
    private JComboBox<Reader> cbReader;
    private JTextField tfDate = new JTextField(new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
    private boolean ok = false;

    public IssueDialog(JFrame owner, List<Book> books, List<Sotr> sotr, List<Reader> readers) {
        super(owner, "Оформление выдачи", true);
        setLayout(new BorderLayout(10, 10));
        cbBook = new JComboBox<>(books.toArray(new Book[0]));
        cbSotr = new JComboBox<>(sotr.toArray(new Sotr[0]));
        cbReader = new JComboBox<>(readers.toArray(new Reader[0]));

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(new EmptyBorder(15, 15, 15, 15));
        form.add(new JLabel("Книга:")); form.add(cbBook);
        form.add(new JLabel("Сотрудник:")); form.add(cbSotr);
        form.add(new JLabel("Читатель:")); form.add(cbReader);
        form.add(new JLabel("Дата выдачи:")); form.add(tfDate);
        add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnOk = new JButton("Выдать"), btnCancel = new JButton("Отмена");
        btnOk.addActionListener(e -> {
            if (cbBook.getSelectedItem() == null || cbSotr.getSelectedItem() == null || cbReader.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Выберите книгу, сотрудника и читателя!");
                return;
            }
            if (!tfDate.getText().trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this, "Дата в формате гггг-ММ-дд");
                return;
            }
            ok = true;
            dispose();
        });
        btnCancel.addActionListener(e -> dispose());
        btns.add(btnOk); btns.add(btnCancel);
        add(btns, BorderLayout.SOUTH);
        pack(); setLocationRelativeTo(owner);
    }
    public boolean isOk() { return ok; }
    public Book getBook() { return (Book) cbBook.getSelectedItem(); }
    public Sotr getSotr() { return (Sotr) cbSotr.getSelectedItem(); }
    public Reader getReader() { return (Reader) cbReader.getSelectedItem(); }
    public String getDateIssue() { return tfDate.getText().trim(); }
}