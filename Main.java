/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author nifsi
 */
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        ArrayList<user_cahya> listUser = new ArrayList<>();

        int menu;

        do {
            System.out.println("=== SIAKAD MINI ===");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tambah Dosen");
            System.out.println("3. Tampilkan Data");
            System.out.println("4. Input Nilai");
            System.out.println("5. Hitung Nilai");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {
                System.out.print("ID Mahasiswa: ");
                String id = input.nextLine();
                System.out.print("Nama: ");
                String nama = input.nextLine();
                System.out.print("Jurusan: ");
                String jurusan = input.nextLine();

                user_cahya mhs = new Mahasiswa(id, nama, jurusan);
                listUser.add(mhs);

            } else if (menu == 2) {
                System.out.print("ID Dosen: ");
                String id = input.nextLine();
                System.out.print("Nama: ");
                String nama = input.nextLine();
                System.out.print("Keahlian: ");
                String keahlian = input.nextLine();

                user_cahya dsn = new Dosen(id, nama, keahlian);
                listUser.add(dsn);

            } else if (menu == 3) {
                for (user_cahya u : listUser) {
                    u.tampilInfo(); // polymorphism
                    System.out.println("----------------");

                }
            }
                else if (menu==4){

                System.out.print("Kode MK: ");
                String kode = input.nextLine();
                System.out.print("Nama MK: ");
                String nama = input.nextLine();
                System.out.print("SKS: ");
                int sks = input.nextInt();
                input.nextLine();

                MataKuliah mk = new MataKuliah(kode, nama, sks);
                mk.tampilMatkul();

            } else if (menu == 5) {
                System.out.print("Nilai Tugas: ");
                double tgs = input.nextDouble();
                System.out.print("Nilai UTS: ");
                double uts = input.nextDouble();
                System.out.print("Nilai UAS: ");
                double uas = input.nextDouble();

                Nilai nilai = new Nilai(tgs, uts, uas);
                System.out.println("Nilai Akhir: " + nilai.hitungNilaiAkhir());
                System.out.println("Grade: " + nilai.getGrade());
            }

        } while (menu != 0);

        System.out.println("Total Mahasiswa: " + Mahasiswa.totalMahasiswa);
    }


}
