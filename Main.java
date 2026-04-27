/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas2;

/**
 *
 * @author USER
 */
public class Main {
    public static void main(String[] args) {
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.tampilData();

        System.out.println("------------------");

        Mahasiswa mhs2 = new Mahasiswa("Jenny", 20);
        mhs2.tampilData();

        System.out.println("Umur dari method: " + mhs2.getUmur());
    }
}