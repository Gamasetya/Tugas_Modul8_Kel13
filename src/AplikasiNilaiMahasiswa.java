import javax.swing.*;
import java.awt.*;

class Mahasiswa {
    private String nama;
    private double[] nilai;

    // Constructor
    public Mahasiswa(String nama, double tugas,
                     double uts, double uas) {
        this.nama = nama;
        this.nilai = new double[]{tugas, uts, uas};
    }

    // Getter
    public String getNama() {
        return nama;
    }

    // Method menghitung nilai rata-rata
    public double hitungNilaiAkhir() {
        double total = 0;

        for (int i = 0; i < nilai.length; i++) {
            total += nilai[i];
        }

        return total / nilai.length;
    }

    // Method menentukan grade
    public String tentukanGrade() {
        double nilaiAkhir = hitungNilaiAkhir();

        if (nilaiAkhir >= 85) {
            return "A (Sangat Baik)";
        } else if (nilaiAkhir >= 75) {
            return "B (Baik)";
        } else if (nilaiAkhir >= 65) {
            return "C (Cukup)";
        } else if (nilaiAkhir >= 50) {
            return "D (Kurang)";
        } else {
            return "E (Tidak Lulus)";
        }
    }
}

public class AplikasiNilaiMahasiswa extends JFrame {

    private JTextField txtNama;
    private JTextField txtTugas;
    private JTextField txtUTS;
    private JTextField txtUAS;
    private JTextArea hasil;

    public AplikasiNilaiMahasiswa() {

        setTitle("Aplikasi Penghitung Nilai Mahasiswa");
        setSize(450, 570);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240, 245, 255));

        JLabel judul = new JLabel(
                "PENGHITUNG NILAI MAHASISWA",
                SwingConstants.CENTER
        );
        judul.setFont(new Font("Arial", Font.BOLD, 18));
        judul.setBounds(30, 20, 380, 35);
        panel.add(judul);

        JLabel nama = new JLabel("Nama Mahasiswa");
        nama.setBounds(40, 85, 150, 25);
        panel.add(nama);

        txtNama = new JTextField();
        txtNama.setBounds(40, 110, 350, 30);
        panel.add(txtNama);

        JLabel tugas = new JLabel("Nilai Tugas");
        tugas.setBounds(40, 155, 150, 25);
        panel.add(tugas);

        txtTugas = new JTextField();
        txtTugas.setBounds(40, 180, 350, 30);
        panel.add(txtTugas);

        JLabel uts = new JLabel("Nilai UTS");
        uts.setBounds(40, 225, 150, 25);
        panel.add(uts);

        txtUTS = new JTextField();
        txtUTS.setBounds(40, 250, 350, 30);
        panel.add(txtUTS);

        JLabel uas = new JLabel("Nilai UAS");
        uas.setBounds(40, 295, 150, 25);
        panel.add(uas);

        txtUAS = new JTextField();
        txtUAS.setBounds(40, 320, 350, 30);
        panel.add(txtUAS);

        JButton btnHitung = new JButton("HITUNG NILAI");
        btnHitung.setBounds(40, 370, 165, 35);
        panel.add(btnHitung);

        JButton btnReset = new JButton("RESET");
        btnReset.setBounds(225, 370, 165, 35);
        panel.add(btnReset);

        hasil = new JTextArea();
        hasil.setEditable(false);
        hasil.setFont(new Font("Monospaced", Font.PLAIN, 13));
        hasil.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(hasil);
        scroll.setBounds(40, 420, 350, 75);
        panel.add(scroll);

        JLabel watermark = new JLabel(
                "Kelompok13 Shift02",
                SwingConstants.CENTER
        );
        watermark.setFont(new Font("Arial", Font.BOLD, 12));
        watermark.setForeground(Color.GRAY);
        watermark.setBounds(40, 505, 350, 25);
        panel.add(watermark);

        // Event tombol hitung
        btnHitung.addActionListener(e -> hitungNilai());

        // Event tombol reset
        btnReset.addActionListener(e -> {
            txtNama.setText("");
            txtTugas.setText("");
            txtUTS.setText("");
            txtUAS.setText("");
            hasil.setText("");
        });

        add(panel);
        setVisible(true);
    }

    // Method untuk memproses perhitungan
    private void hitungNilai() {

        try {
            String nama = txtNama.getText().trim();

            if (nama.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this, "Nama mahasiswa harus diisi!"
                );
                return;
            }

            double tugas = Double.parseDouble(
                    txtTugas.getText()
            );

            double uts = Double.parseDouble(
                    txtUTS.getText()
            );

            double uas = Double.parseDouble(
                    txtUAS.getText()
            );

            // Validasi nilai
            if (tugas < 0 || tugas > 100 ||
                    uts < 0 || uts > 100 ||
                    uas < 0 || uas > 100) {

                JOptionPane.showMessageDialog(
                        this, "Nilai harus antara 0 sampai 100!"
                );
                return;
            }

            // Membuat object mahasiswa
            Mahasiswa mhs = new Mahasiswa(
                    nama, tugas, uts, uas
            );

            double nilaiAkhir = mhs.hitungNilaiAkhir();
            String grade = mhs.tentukanGrade();

            // Menampilkan hasil
            hasil.setText(
                    "Nama         : " + mhs.getNama() +
                            "\nNilai Akhir  : " +
                            String.format("%.2f", nilaiAkhir) +
                            "\nGrade        : " + grade
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Masukkan nilai menggunakan angka yang valid!"
            );
        }
    }

    public static void main(String[] args) {
        new AplikasiNilaiMahasiswa();
    }
}