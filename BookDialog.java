import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BookDialog extends JDialog {
    private JTextField tfTitle = new JTextField();
    private JTextField tfPubYear = new JTextField();
    private JTextField tfRack = new JTextField();
    private JComboBox<String> cbCondition = new JComboBox<>(new String[]{"Отличное", "Хорошее", "Удовлетворительное", "Новое"});
    private boolean ok = false;

    public BookDialog(JFrame owner) {
        super(owner, "Новая книга", true);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 10));
        form.setBorder(new EmptyBorder(15, 15, 15, 15));
        form.add(new JLabel("Название:"));
        form.add(tfTitle);
        form.add(new JLabel("Год издания:"));
        form.add(tfPubYear);
        form.add(new JLabel("Стеллаж:"));
        form.add(tfRack);
        form.add(new JLabel("Состояние:"));
        form.add(cbCondition);
        add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnOk = new JButton("OK");
        JButton btnCancel = new JButton("Отмена");
        
        btnOk.addActionListener(e -> {
            if (tfTitle.getText().trim().isEmpty() || tfPubYear.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Заполните название и год!");
                return;
            }
            try {
                Integer.parseInt(tfPubYear.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Год должен быть числом!");
                return;
            }
            ok = true;
            dispose();
        });
        
        btnCancel.addActionListener(e -> dispose());
        btns.add(btnOk);
        btns.add(btnCancel);
        add(btns, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(owner);
    }

    public boolean isOk() { return ok; }
    public String getTitle() { return tfTitle.getText().trim(); }
    public int getPubYear() { return Integer.parseInt(tfPubYear.getText().trim()); }
    public String getRack() { return tfRack.getText().trim(); }
    public String getCondition() { return (String) cbCondition.getSelectedItem(); }
}