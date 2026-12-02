import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Date;

public class AuthorDialog extends JDialog {
    private JTextField tfFam = new JTextField();
    private JTextField tfName = new JTextField();
    private JTextField tfOtch = new JTextField();
    private JTextField tfDate = new JTextField("1990-01-01");
    private boolean ok = false;

    public AuthorDialog(JFrame owner) {
        super(owner, "Новый автор", true);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(new EmptyBorder(15, 15, 15, 15));
        form.add(new JLabel("Фамилия:")); form.add(tfFam);
        form.add(new JLabel("Имя:")); form.add(tfName);
        form.add(new JLabel("Отчество:")); form.add(tfOtch);
        form.add(new JLabel("Дата рождения:")); form.add(tfDate);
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
    public String getFam() { return tfFam.getText().trim(); }
    public String getName() { return tfName.getText().trim(); }
    public String getOtch() { return tfOtch.getText().trim(); }
    public Date getDateBirth() { return Date.valueOf(tfDate.getText().trim()); }
}