package P6;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SearchMahasiswa extends JFrame {

    private Connection conn;
    private DefaultTableModel model;

    private JTextField txtSearch;
    private JComboBox<String> cmbKategori;
    private JTable table;
    private JLabel lblHasil;
    private JButton btnReset;

    public SearchMahasiswa() {
        initComponents();
        koneksi();
        loadData("", "Semua");
    }

    private void koneksi() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/pemrograman2",
                "root",
                ""
            );
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Koneksi gagal: " + e.getMessage());
        }
    }

    private void initComponents() {
        setTitle("Search Data Mahasiswa");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new java.awt.GridBagLayout());

        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.insets = new java.awt.Insets(5,5,5,5);
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;

        JLabel lblSearch = new JLabel("Cari:");
        txtSearch = new JTextField();

        String[] kategori = {"Semua", "NIM", "Nama", "Semester", "Kelas"};
        cmbKategori = new JComboBox<>(kategori);

        btnReset = new JButton("Reset");
        lblHasil = new JLabel("Ditemukan: 0 data");

        model = new DefaultTableModel(
            new Object[]{"NIM", "Nama", "Semester", "Kelas"}, 0
        );
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // Layout
        c.gridx=0; c.gridy=0; add(lblSearch,c);
        c.gridx=1; c.gridy=0; add(cmbKategori,c);
        c.gridx=2; c.gridy=0; c.weightx=1; add(txtSearch,c);
        c.weightx=0;
        c.gridx=3; c.gridy=0; add(btnReset,c);

        c.gridx=0; c.gridy=1; c.gridwidth=4; add(lblHasil,c);

        c.gridx=0; c.gridy=2; c.gridwidth=4;
        c.fill = java.awt.GridBagConstraints.BOTH;
        c.weightx=1; c.weighty=1;
        add(scroll,c);

        // Event
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                cari();
            }
        });

        cmbKategori.addActionListener(e -> cari());

        btnReset.addActionListener(e -> {
            txtSearch.setText("");
            cmbKategori.setSelectedIndex(0);
            loadData("", "Semua");
        });
    }

    private void loadData(String keyword, String kategori) {
        model.setRowCount(0);

        try {
            String sql;
            PreparedStatement ps;

            if (keyword.isEmpty()) {
                sql = "SELECT * FROM datamhs";
                ps = conn.prepareStatement(sql);
            } else if (kategori.equals("Semua")) {
                sql = "SELECT * FROM datamhs WHERE nim LIKE ? OR nama LIKE ? OR semester LIKE ? OR kelas LIKE ?";
                ps = conn.prepareStatement(sql);
                String key = "%" + keyword + "%";
                ps.setString(1, key);
                ps.setString(2, key);
                ps.setString(3, key);
                ps.setString(4, key);
            } else {
                String kolom = kategori.toLowerCase();
                sql = "SELECT * FROM datamhs WHERE " + kolom + " LIKE ?";
                ps = conn.prepareStatement(sql);
                ps.setString(1, "%" + keyword + "%");
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("semester"),
                    rs.getString("kelas")
                });
            }

            lblHasil.setText("Ditemukan: " + model.getRowCount() + " data");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal load: " + e.getMessage());
        }
    }

    private void cari() {
        String keyword = txtSearch.getText().trim();
        String kategori = cmbKategori.getSelectedItem().toString();
        loadData(keyword, kategori);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SearchMahasiswa().setVisible(true));
    }
}