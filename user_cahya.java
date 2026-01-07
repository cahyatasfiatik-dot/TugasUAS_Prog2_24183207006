/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nifsi
 */
public abstract class user_cahya {

    // atribut
    private String id;
    private String nama;

    // constructor kosong
    public user_cahya() {
    }

    // constructor berparameter
    public user_cahya(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // getter setter
    public String getid() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getnama() {
        return nama;
    }

    public void setnama(String nama) {
        this.nama = nama;
    }

    // method abstract
    public abstract void tampilInfo();


    
}
