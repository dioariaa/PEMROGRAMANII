package P5;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CrudMahasiswa extends JFrame {

    private Connection conn;
    private DefaultTableModel model;

    private JTextField txtNim, txtNama, txtSemester, txtKelas;
    private JTable table;
    private JButton btnSimpan, btnUpdate, btnHapus, btnReset;

    public CrudMahasiswa() {
        initComponents();
        koneksi();
        loadData();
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
        setTitle("CRUD Mahasiswa");
        setSize(520, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new java.awt.GridBagLayout());

        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.insets = new java.awt.Insets(5,5,5,5);
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;

        JLabel lblNim = new JLabel("NIM");
        JLabel lblNama = new JLabel("Nama");
        JLabel lblSemester = new JLabel("Semester");
        JLabel lblKelas = new JLabel("Kelas");

        txtNim = new JTextField();
        txtNama = new JTextField();
        txtSemester = new JTextField();
        txtKelas = new JTextField();

        btnSimpan = new JButton("Simpan");
        btnUpdate = new JButton("Update");
        btnHapus = new JButton("Hapus");
        btnReset = new JButton("Reset");

        model = new DefaultTableModel(
            new Object[]{"NIM", "Nama", "Semester", "Kelas"}, 0
        );
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // Layout
        c.gridx=0; c.gridy=0; add(lblNim,c);
        c.gridx=1; c.gridy=0; c.gridwidth=2; add(txtNim,c); c.gridwidth=1;

        c.gridx=0; c.gridy=1; add(lblNama,c);
        c.gridx=1; c.gridy=1; c.gridwidth=2; add(txtNama,c); c.gridwidth=1;

        c.gridx=0; c.gridy=2; add(lblSemester,c);
        c.gridx=1; c.gridy=2; c.gridwidth=2; add(txtSemester,c); c.gridwidth=1;

        c.gridx=0; c.gridy=3; add(lblKelas,c);
        c.gridx=1; c.gridy=3; c.gridwidth=2; add(txtKelas,c); c.gridwidth=1;

        c.gridx=0; c.gridy=4; add(btnSimpan,c);
        c.gridx=1; c.gridy=4; add(btnUpdate,c);
        c.gridx=2; c.gridy=4; add(btnHapus,c);
        c.gridx=3; c.gridy=4; add(btnReset,c);

        c.gridx=0; c.gridy=5; c.gridwidth=4;
        c.fill = java.awt.GridBagConstraints.BOTH;
        c.weightx=1; c.weighty=1;
        add(scroll,c);

        // Event
        btnSimpan.addActionListener(e -> simpan());
        btnUpdate.addActionListener(e -> update());
        btnHapus.addActionListener(e -> hapus());
        btnReset.addActionListener(e -> reset());

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                int row = table.getSelectedRow();
                txtNim.setText(model.getValueAt(row,0).toString());
                txtNama.setText(model.getValueAt(row,1).toString());
                txtSemester.setText(model.getValueAt(row,2).toString());
                txtKelas.setText(model.getValueAt(row,3).toString());
            }
        });
    }

    private void loadData() {
        model.setRowCount(0);
        try {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM datamhs");

            while(rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nim"),
                    rs.getString("nama"),
                    rs.getString("semester"),
                    rs.getString("kelas")
                });
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
        }
    }

    private boolean validasi() {
        if(txtNim.getText().isEmpty() ||
           txtNama.getText().isEmpty() ||
           txtSemester.getText().isEmpty() ||
           txtKelas.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua field wajib diisi!");
            return false;
        }
        return true;
    }

    private void simpan() {
        if(!validasi()) return;

        try {
            String sql = "INSERT INTO datamhs VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNim.getText());
            ps.setString(2, txtNama.getText());
            ps.setInt(3, Integer.parseInt(txtSemester.getText()));
            ps.setString(4, txtKelas.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data tersimpan");
            reset();
            loadData();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal simpan: " + e.getMessage());
        }
    }

    private void update() {
        if(!validasi()) return;

        try {
            String sql = "UPDATE datamhs SET nama=?, semester=?, kelas=? WHERE nim=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, txtNama.getText());
            ps.setInt(2, Integer.parseInt(txtSemester.getText()));
            ps.setString(3, txtKelas.getText());
            ps.setString(4, txtNim.getText());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data diupdate");
            reset();
            loadData();
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal update: " + e.getMessage());
        }
    }

    private void hapus() {
        if(txtNim.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu!");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(this, "Hapus data?");
        if(konfirmasi == JOptionPane.YES_OPTION) {
            try {
                String sql = "DELETE FROM datamhs WHERE nim=?";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, txtNim.getText());
                ps.executeUpdate();

                JOptionPane.showMessageDialog(this, "Data dihapus");
                reset();
                loadData();
            } catch(Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal hapus: " + e.getMessage());
            }
        }
    }

    private void reset() {
        txtNim.setText("");
        txtNama.setText("");
        txtSemester.setText("");
        txtKelas.setText("");
        txtNim.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CrudMahasiswa().setVisible(true));
    }
}