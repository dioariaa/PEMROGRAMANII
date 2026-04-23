package P3;

import javax.swing.JOptionPane;

public class KalkulatorGUI extends javax.swing.JFrame {

    public KalkulatorGUI() {
        initComponents();
    }

    private int hitungJumlah(int a, int b) {
        return a + b;
    }

    private void resetField() {
        txtAngka1.setText("");
        txtAngka2.setText("");
        txtHasil.setText("");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        lblAngka1 = new javax.swing.JLabel();
        lblAngka2 = new javax.swing.JLabel();
        lblHasil = new javax.swing.JLabel();

        txtAngka1 = new javax.swing.JTextField();
        txtAngka2 = new javax.swing.JTextField();
        txtHasil = new javax.swing.JTextField();

        btnTambah = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Kalkulator Sederhana");

        lblAngka1.setText("Angka Pertama");
        lblAngka2.setText("Angka Kedua");
        lblHasil.setText("Hasil");

        txtHasil.setEditable(false);

        btnTambah.setText("Tambah");
        btnReset.setText("Reset");
        btnExit.setText("Exit");

        btnTambah.addActionListener(evt -> btnTambahActionPerformed());
        btnReset.addActionListener(evt -> resetField());
        btnExit.addActionListener(evt -> System.exit(0));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createSequentialGroup()
                .addGap(30)
                .addGroup(layout.createParallelGroup()
                    .addComponent(lblAngka1)
                    .addComponent(lblAngka2)
                    .addComponent(lblHasil)
                    .addComponent(btnTambah))
                .addGap(30)
                .addGroup(layout.createParallelGroup()
                    .addComponent(txtAngka1, 150, 150, 150)
                    .addComponent(txtAngka2, 150, 150, 150)
                    .addComponent(txtHasil, 150, 150, 150)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnReset)
                        .addGap(20)
                        .addComponent(btnExit)))
                .addGap(30)
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addGap(20)
                .addGroup(layout.createParallelGroup()
                    .addComponent(lblAngka1)
                    .addComponent(txtAngka1, 25, 25, 25))
                .addGap(20)
                .addGroup(layout.createParallelGroup()
                    .addComponent(lblAngka2)
                    .addComponent(txtAngka2, 25, 25, 25))
                .addGap(20)
                .addGroup(layout.createParallelGroup()
                    .addComponent(lblHasil)
                    .addComponent(txtHasil, 25, 25, 25))
                .addGap(30)
                .addGroup(layout.createParallelGroup()
                    .addComponent(btnTambah)
                    .addComponent(btnReset)
                    .addComponent(btnExit))
                .addGap(20)
        );

        pack();
        setLocationRelativeTo(null);
    }

    private void btnTambahActionPerformed() {
        try {
            if (txtAngka1.getText().isEmpty() || txtAngka2.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Field tidak boleh kosong!");
                return;
            }

            int a = Integer.parseInt(txtAngka1.getText());
            int b = Integer.parseInt(txtAngka2.getText());

            int hasil = hitungJumlah(a, b);
            txtHasil.setText(String.valueOf(hasil));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Input harus angka!");
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new KalkulatorGUI().setVisible(true));
    }

    private javax.swing.JButton btnTambah, btnReset, btnExit;
    private javax.swing.JLabel lblAngka1, lblAngka2, lblHasil;
    private javax.swing.JTextField txtAngka1, txtAngka2, txtHasil;
}