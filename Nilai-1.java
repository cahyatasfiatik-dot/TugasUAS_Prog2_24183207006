/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author nifsi
 */
public class Nilai implements Penilaian{
    
    private double tugas;
    private double uts;
    private double uas;

    public Nilai() {
    }

    public Nilai(double tugas, double uts, double uas) {
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }

    @Override
    public double hitungNilaiAkhir() {
        double hasil;
        hasil = (tugas * 0.3) + (uts * 0.3) + (uas * 0.4);
        return hasil;
    }

    public String getGrade() {
        double nilai = hitungNilaiAkhir();

        if (nilai >= 80) {
            return "A";
        } else if (nilai >= 70) {
            return "B";
        } else if (nilai >= 60) {
            return "C";
        } else {
            return "D";
        }
    }


}
