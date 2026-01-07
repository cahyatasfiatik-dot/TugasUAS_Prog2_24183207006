/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nifsi
 */
public class Mahasiswa extends user_cahya{

    private String jurusan;

    // static variable
    public static int totalMahasiswa = 0;

    // constructor kosong
    public Mahasiswa() {
        totalMahasiswa++;
    }

    // constructor parameter
    public Mahasiswa(String id, String nama, String jurusan) {
        super(id, nama);
        this.jurusan = jurusan;
        totalMahasiswa++;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    // override method
    @Override
    public void tampilInfo() {
        System.out.println("Mahasiswa");
        System.out.println("ID     : " + getid());
        System.out.println("Nama   : " + getnama());
        System.out.println("Jurusan: " + jurusan);
        System.out.println("---------------------");
    }


}
