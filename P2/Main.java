package P2;

import java.util.Scanner;

class Mahasiswa {
    private String nim;
    private String nama;
    private float uts;
    private float uas;

    // Constructor
    public Mahasiswa(String nim, String nama, float uts, float uas) {
        this.nim = nim;
        this.nama = nama;
        this.uts = uts;
        this.uas = uas;
    }

    public double hitungRata() {
        return (uts + uas) / 2.0;
    }

    public String hitungGrade() {
        double rata = hitungRata();

        if (rata < 50) return "E";
        else if (rata < 60) return "D";
        else if (rata < 70) return "C";
        else if (rata < 80) return "B";
        else return "A";
    }

    public void tampilkanData() {
        System.out.println("\n=== HASIL ===");
        System.out.println("NIM  : " + nim);
        System.out.println("Nama : " + nama);
        System.out.println("Rata : " + hitungRata());
        System.out.println("Grade: " + hitungGrade());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("NIM  : ");
        String nim = input.next();

        input.nextLine(); // buang newline

        System.out.print("Nama : ");
        String nama = input.nextLine();

        System.out.print("UTS  : ");
        float uts = input.nextFloat();

        System.out.print("UAS  : ");
        float uas = input.nextFloat();

        // bikin object
        Mahasiswa mhs = new Mahasiswa(nim, nama, uts, uas);

        // tampilkan hasil
        mhs.tampilkanData();
    }
}