import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class MainWindow extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable tableBooks, tableAuthors, tableAuthorship, tableSotr, tableReaders, tableIssuance;
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color BG_COLOR = new Color(245, 246, 250);
    private final Font MAIN_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 16);

    public MainWindow() {
        super("Библиотечная система");
        setSize(1050, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_COLOR);
        Database.testConnection();
        
        UIManager.put("Label.font", MAIN_FONT);
        UIManager.put("Button.font", MAIN_FONT);
        UIManager.put("Table.font", MAIN_FONT);
        UIManager.put("TabbedPane.font", MAIN_FONT);

        tabbedPane = new JTabbedPane();
        tabbedPane.setBackground(BG_COLOR);
        tableBooks = createStyledTable();
        tableAuthors = createStyledTable();
        tableAuthorship = createStyledTable();
        tableSotr = createStyledTable();
        tableReaders = createStyledTable();
        tableIssuance = createStyledTable();
    
        JButton btnAddBook = createStyledButton("Добавить книгу");
        btnAddBook.addActionListener(e -> {
            BookDialog dlg = new BookDialog(this);
            dlg.setVisible(true);
            if (dlg.isOk()) {
                Book newBook = new Book(0, dlg.getCondition(), dlg.getRack(), dlg.getPubYear(), dlg.getTitle());
                if (new BookDAO().addBook(newBook)) {
                    loadBooks();
                    JOptionPane.showMessageDialog(this, "Книга добавлена!", "Успех", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Ошибка!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        tabbedPane.addTab("Книги", createTablePanel(tableBooks, "Список книг", btnAddBook));

        JButton btnAddAuthor = createStyledButton("Добавить автора");
        btnAddAuthor.addActionListener(e -> {
            AuthorDialog dlg = new AuthorDialog(this);
            dlg.setVisible(true);
            if (dlg.isOk()) {
                Author a = new Author(0, dlg.getName(), dlg.getFam(), dlg.getOtch(), dlg.getDateBirth());
                if (new AuthorDAO().addAuthor(a)) {
                    loadAuthors();
                    JOptionPane.showMessageDialog(this, "Автор добавлен!", "Успех", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Ошибка!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        tabbedPane.addTab("Авторы", createTablePanel(tableAuthors, "Список авторов", btnAddAuthor));

        JButton btnAddAuthorship = createStyledButton("Добавить авторство");
        btnAddAuthorship.addActionListener(e -> {
            List<Book> books = new BookDAO().getAllBooks();
            List<Author> authors = new AuthorDAO().getAllAuthors();
            if (books.isEmpty() || authors.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Сначала добавьте книги и авторов!");
                return;
            }
            AuthorshipDialog dlg = new AuthorshipDialog(this, books, authors);
            dlg.setVisible(true);
            if (dlg.isOk()) {
                if (new AuthorshipDAO().addAuthorship(dlg.getBook().getIdBook(), dlg.getAuthor().getIdAuthor())) {
                    loadAuthorship();
                    JOptionPane.showMessageDialog(this, "Авторство добавлено!", "Успех", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Ошибка!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        tabbedPane.addTab("Авторство", createTablePanel(tableAuthorship, "Связь книг и авторов", btnAddAuthorship));

        JButton btnAddSotr = createStyledButton("Добавить сотрудника");
        btnAddSotr.addActionListener(e -> {
            PersonDialog dlg = new PersonDialog(this, "Новый сотрудник");
            dlg.setVisible(true);
            if (dlg.isOk()) {
                Sotr s = new Sotr(0, dlg.getFam(), dlg.getName(), dlg.getOtch(), dlg.getTel());
                if (new SotrDAO().addSotr(s)) {
                    loadSotrudniki();
                    JOptionPane.showMessageDialog(this, "Сотрудник добавлен!", "Успех", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Ошибка!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        tabbedPane.addTab("Сотрудники", createTablePanel(tableSotr, "Список сотрудников", btnAddSotr));

        JButton btnAddReader = createStyledButton("Добавить читателя");
        btnAddReader.addActionListener(e -> {
            PersonDialog dlg = new PersonDialog(this, "Новый читатель");
            dlg.setVisible(true);
            if (dlg.isOk()) {
                Reader r = new Reader(0, dlg.getFam(), dlg.getName(), dlg.getOtch(), dlg.getTel());
                if (new ReaderDAO().addReader(r)) {
                    loadReaders();
                    JOptionPane.showMessageDialog(this, "Читатель добавлен!", "Успех", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Ошибка!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        tabbedPane.addTab("Читатели", createTablePanel(tableReaders, "Список читателей", btnAddReader));

        JButton btnIssueBook = createStyledButton("Оформить выдачу");
        btnIssueBook.addActionListener(e -> {
            List<Book> books = new BookDAO().getAvailableBooks();
            List<Sotr> sotr = new SotrDAO().getAllSotrudniki();
            List<Reader> readers = new ReaderDAO().getAllReaders();
            if (books.isEmpty() || sotr.isEmpty() || readers.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Не хватает данных для выдачи.", "Внимание", JOptionPane.WARNING_MESSAGE);
                return;
            }
            IssueDialog dlg = new IssueDialog(this, books, sotr, readers);
            dlg.setVisible(true);
            if (dlg.isOk()) {
                Book b = dlg.getBook();
                boolean ok = new IssuanceDAO().addIssuance(b.getIdBook(), dlg.getSotr().getIdSotr(), dlg.getReader().getIdReader(), dlg.getDateIssue());
                if (ok) {
                    new BookDAO().setCondition(b.getIdBook(), "выдана");
                    loadIssuance();
                    loadBooks();
                    JOptionPane.showMessageDialog(this, "Книга выдана!", "Успех", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Ошибка!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        JButton btnReturnBook = createStyledButton("Оформить приём");
        btnReturnBook.addActionListener(e -> {
            int row = tableIssuance.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Выберите строку!", "Внимание", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int idIssuance = (int) tableIssuance.getValueAt(row, 0);
            String currentReturn = (String) tableIssuance.getValueAt(row, 5);
            if (currentReturn != null && !currentReturn.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Уже возвращена!", "Внимание", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String date = JOptionPane.showInputDialog(this, "Дата возврата (гггг-ММ-дд):", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
            if (date == null || date.trim().isEmpty() || !date.trim().matches("\\d{4}-\\d{2}-\\d{2}")) {
                JOptionPane.showMessageDialog(this, "Неверная дата!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }
            int idBook = new IssuanceDAO().getBookIdByIssuance(idIssuance);
            if (new IssuanceDAO().returnBook(idIssuance, date.trim())) {
                if (idBook > 0) new BookDAO().setCondition(idBook, "в наличии");
                loadIssuance();
                loadBooks();
                JOptionPane.showMessageDialog(this, "Книга принята!", "Успех", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "Ошибка!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        });
        tabbedPane.addTab("Выдача", createTablePanel(tableIssuance, "Журнал выдачи книг", btnIssueBook, btnReturnBook));

        JButton refreshButton = createStyledButton("Обновить данные");
        refreshButton.addActionListener(e -> loadAllData());
        JButton exitButton = createStyledButton("Выход");
        exitButton.setBackground(new Color(231, 76, 60));
        exitButton.addActionListener(e -> System.exit(0));

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG_COLOR);
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);
        loadAllData();
    }

    private JTable createStyledTable() {
        JTable table = new JTable();
        table.setRowHeight(25);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(189, 195, 199));
        table.setSelectionForeground(Color.BLACK);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setBackground(PRIMARY_COLOR);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setPreferredSize(new Dimension(0, 30));
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (!isSelected) c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(250, 250, 250));
                return c;
            }
        });
        return table;
    }

    private JButton createStyledButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(PRIMARY_COLOR);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private JPanel createTablePanel(JTable table, String title, JButton... buttons) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(TITLE_FONT);
        titleLabel.setForeground(new Color(44, 62, 80));
        titleLabel.setBorder(new EmptyBorder(15, 10, 15, 10));
        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        if (buttons.length > 0) {
            JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
            btnPanel.setBackground(BG_COLOR);
            btnPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
            for (JButton b : buttons) btnPanel.add(b);
            panel.add(btnPanel, BorderLayout.SOUTH);
        }
        return panel;
    }

    private void loadAllData() {
        loadBooks(); loadAuthors(); loadAuthorship(); loadSotrudniki(); loadReaders(); loadIssuance();
    }

    private void loadBooks() {
        List<Book> list = new BookDAO().getAllBooks();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID"); model.addColumn("Название"); model.addColumn("Год"); model.addColumn("Стеллаж"); model.addColumn("Состояние");
        for (Book b : list) model.addRow(new Object[]{b.getIdBook(), b.getTitle(), b.getPubYear(), b.getRack(), b.getConditionBook()});
        tableBooks.setModel(model);
    }

    private void loadAuthors() {
        List<Author> list = new AuthorDAO().getAllAuthors();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID"); model.addColumn("Фамилия"); model.addColumn("Имя"); model.addColumn("Отчество"); model.addColumn("Дата рождения");
        for (Author a : list) model.addRow(new Object[]{a.getIdAuthor(), a.getFam(), a.getName(), a.getOtchestvo(), a.getDateBirth()});
        tableAuthors.setModel(model);
    }

    private void loadAuthorship() {
        List<Authorship> list = new AuthorshipDAO().getAllAuthorship();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID"); model.addColumn("Книга"); model.addColumn("Автор");
        for (Authorship a : list) model.addRow(new Object[]{a.getIdAuthorship(), a.getBookTitle(), a.getAuthorFam()});
        tableAuthorship.setModel(model);
    }

    private void loadSotrudniki() {
        List<Sotr> list = new SotrDAO().getAllSotrudniki();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID"); model.addColumn("Фамилия"); model.addColumn("Имя"); model.addColumn("Отчество"); model.addColumn("Телефон");
        for (Sotr s : list) model.addRow(new Object[]{s.getIdSotr(), s.getFam(), s.getName(), s.getOtchestvo(), s.getTelefon()});
        tableSotr.setModel(model);
    }

    private void loadReaders() {
        List<Reader> list = new ReaderDAO().getAllReaders();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID"); model.addColumn("Фамилия"); model.addColumn("Имя"); model.addColumn("Отчество"); model.addColumn("Телефон");
        for (Reader r : list) model.addRow(new Object[]{r.getIdReader(), r.getFam(), r.getName(), r.getOtchestvo(), r.getTelefon()});
        tableReaders.setModel(model);
    }

    private void loadIssuance() {
        List<Issuance> list = new IssuanceDAO().getAllIssuance();
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID"); model.addColumn("Книга"); model.addColumn("Сотрудник"); model.addColumn("Читатель"); model.addColumn("Дата выдачи"); model.addColumn("Дата возврата");
        for (Issuance i : list) model.addRow(new Object[]{i.getIdIssuance(), i.getBookTitle(), i.getSotrFam(), i.getReaderFam(), i.getDateIssue(), i.getDateReturn()});
        tableIssuance.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}