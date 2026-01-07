/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nifsi
 */
public class MataKuliah {

    private String kode;
    private String namaMk;
    private int sks;

    public MataKuliah() {
    }

    public MataKuliah(String kode, String namaMk, int sks) {
        this.kode = kode;
        this.namaMk = namaMk;
        this.sks = sks;
    }

    // getter & setter
    public String getkode() {
        return kode;
    }

    public void setkode(String kode) {
        this.kode = kode;
    }

    public String getnamaMk() {
        return namaMk;
    }

    public void setnamaMk(String namaMk) {
        this.namaMk = namaMk;
    }

    public int getsks() {
        return sks;
    }

    public void setsks(int sks) {
        this.sks = sks;
    }

    public void tampilMatkul() {
        System.out.println(kode + " - " + namaMk + " (" + sks + " SKS)");
    }


}
