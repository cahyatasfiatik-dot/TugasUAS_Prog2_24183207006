/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nifsi
 */
public class Dosen extends user_cahya{

    private String keahlian;

    public Dosen() {}

    public Dosen(String id, String nama, String keahlian) {
        super(id, nama);
        this.keahlian = keahlian;
    }

    public String getKeahlian() {
        return keahlian;
    }

    public void setKeahlian(String keahlian) {
        this.keahlian = keahlian;
    }

    @Override
    public void tampilInfo() {
        System.out.println("Dosen");
        System.out.println("ID      : " + getid());
        System.out.println("Nama    : " + getnama());
        System.out.println("Keahlian: " + keahlian);
        System.out.println("---------------------");
    }


}
