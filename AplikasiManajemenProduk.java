import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import java.util.List;

// 2. Implementasi konsep OOP dalam pembuatan kelas dan objek
class Produk {
    private String nama;
    private String kategori;
    private double harga;

    public Produk(String nama, String kategori, double harga) {
        this.nama = nama;
        this.kategori = kategori;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public String getKategori() { return kategori; }
    public double getHarga() { return harga; }

    @Override
    public String toString() {
        return "Nama: " + nama + " | Kategori: " + kategori + " | Harga: Rp" + harga;
    }
}

// 6. Gunakan GUI (Swing) agar aplikasi lebih interaktif
public class AplikasiManajemenProduk extends JFrame {
    
    // a. Stack untuk Menyimpan Produk
    private Stack<Produk> gudangStack; 
    
    private JTextArea displayArea;
    private JTextField txtNama, txtKategori, txtHarga, txtCari;

    public AplikasiManajemenProduk() {
        gudangStack = new Stack<>();

        setTitle("Aplikasi Manajemen Produk - Gudang");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel Input (Atas)
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Input Data Produk"));
        
        inputPanel.add(new JLabel("Nama Produk:"));
        txtNama = new JTextField();
        inputPanel.add(txtNama);
        
        inputPanel.add(new JLabel("Kategori:"));
        txtKategori = new JTextField();
        inputPanel.add(txtKategori);
        
        inputPanel.add(new JLabel("Harga:"));
        txtHarga = new JTextField();
        inputPanel.add(txtHarga);

        // Panel Tombol Aksi (Tengah)
        JPanel actionPanel = new JPanel(new FlowLayout());
        
        JButton btnTambah = new JButton("Tambah Produk");
        JButton btnHapus = new JButton("Hapus Produk (Pop)");
        JButton btnSortHarga = new JButton("Urutkan (Harga)");
        JButton btnSortKategori = new JButton("Urutkan (Kategori)");
        
        txtCari = new JTextField(10);
        JButton btnCari = new JButton("Cari Nama");

        actionPanel.add(btnTambah);
        actionPanel.add(btnHapus);
        actionPanel.add(btnSortHarga);
        actionPanel.add(btnSortKategori);
        actionPanel.add(txtCari);
        actionPanel.add(btnCari);

        // Panel Display (Bawah)
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Daftar Stok Produk (Tumpukan / Stack)"));

        add(inputPanel, BorderLayout.NORTH);
        add(actionPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        // --- EVENT LISTENERS ---

        // b. Tombol untuk menambah produk (Push ke Stack)
        btnTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String nama = txtNama.getText();
                    String kategori = txtKategori.getText();
                    double harga = Double.parseDouble(txtHarga.getText());

                    Produk produkBaru = new Produk(nama, kategori, harga);
                    gudangStack.push(produkBaru); // Menyimpan ke Stack
                    
                    // f. Debugging: Log sistem pemantauan stok
                    System.out.println("[LOG] Produk Ditambahkan: " + produkBaru.getNama());
                    
                    updateDisplay();
                    kosongkanInput();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Error: Harga harus berupa angka!", "Input Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // b & e. Tombol menghapus produk & Exception Handling saat stok kosong
        btnHapus.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Mengambil produk dari tumpukan teratas (LIFO)
                    Produk produkDihapus = gudangStack.pop(); 
                    
                    // f. Debugging
                    System.out.println("[LOG] Produk Dihapus: " + produkDihapus.getNama());
                    
                    JOptionPane.showMessageDialog(null, "Produk dihapus: " + produkDihapus.getNama());
                    updateDisplay();
                } catch (EmptyStackException ex) {
                    // e. Tangani error saat pengguna mencoba menghapus produk saat stok kosong
                    System.err.println("[LOG ERROR] Gagal menghapus: Stok gudang kosong!");
                    JOptionPane.showMessageDialog(null, "Gagal menghapus: Stok gudang saat ini kosong!", "Stack Kosong", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        // c. Sorting berdasarkan Harga
        btnSortHarga.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gudangStack.isEmpty()) return;
                List<Produk> listCopy = new ArrayList<>(gudangStack);
                listCopy.sort(Comparator.comparingDouble(Produk::getHarga));
                displayList(listCopy, "Diurutkan berdasarkan Harga");
            }
        });

        // c. Sorting berdasarkan Kategori
        btnSortKategori.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (gudangStack.isEmpty()) return;
                List<Produk> listCopy = new ArrayList<>(gudangStack);
                listCopy.sort(Comparator.comparing(Produk::getKategori));
                displayList(listCopy, "Diurutkan berdasarkan Kategori");
            }
        });

        // d. Searching: Pencarian produk berdasarkan nama
        btnCari.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String keyword = txtCari.getText().toLowerCase();
                boolean found = false;
                displayArea.setText("--- Hasil Pencarian untuk '" + keyword + "' ---
");
                
                for (Produk p : gudangStack) {
                    if (p.getNama().toLowerCase().contains(keyword)) {
                        displayArea.append(p.toString() + "
");
                        found = true;
                    }
                }
                
                if (!found) {
                    displayArea.append("Produk tidak ditemukan.\n");
                }
            }
        });
    }

    // Method untuk memperbarui tampilan teks dengan isi Stack saat ini
    private void updateDisplay() {
        displayArea.setText("");
        if (gudangStack.isEmpty()) {
            displayArea.setText("Gudang kosong.");
            return;
        }
        
        displayArea.append("--- Posisi Tumpukan Barang (Atas ke Bawah) ---\n");
        // Menampilkan stack dari atas (elemen terakhir yang dimasukkan) ke bawah
        for (int i = gudangStack.size() - 1; i >= 0; i--) {
            displayArea.append("[" + (i+1) + "] " + gudangStack.get(i).toString() + "\n");
        }
    }

    // Method untuk menampilkan List hasil sorting (tanpa merusak urutan asli Stack)
    private void displayList(List<Produk> list, String judul) {
        displayArea.setText("--- " + judul + " ---\n");
        for (Produk p : list) {
            displayArea.append(p.toString() + "\n");
        }
    }

    private void kosongkanInput() {
        txtNama.setText("");
        txtKategori.setText("");
        txtHarga.setText("");
        txtNama.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AplikasiManajemenProduk().setVisible(true);
            }
        });
    }
}
