import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class PersonDialog extends JDialog {
    private JTextField tfFam = new JTextField(), tfName = new JTextField(), tfOtch = new JTextField(), tfTel = new JTextField();
    private boolean ok = false;

    public PersonDialog(JFrame owner, String title) {
        super(owner, title, true);
        setLayout(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(new EmptyBorder(15, 15, 15, 15));
        form.add(new JLabel("Фамилия:")); form.add(tfFam);
        form.add(new JLabel("Имя:")); form.add(tfName);
        form.add(new JLabel("Отчество:")); form.add(tfOtch);
        form.add(new JLabel("Телефон:")); form.add(tfTel);
        add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnOk = new JButton("OK"), btnCancel = new JButton("Отмена");
        btnOk.addActionListener(e -> {
            if (tfFam.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Введите фамилию!");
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
    public String getFam() { return tfFam.getText().trim(); }
    public String getName() { return tfName.getText().trim(); }
    public String getOtch() { return tfOtch.getText().trim(); }
    public String getTel() { return tfTel.getText().trim(); }
}