/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buat.pretest;

import java.util.Scanner;

/**
 *
 * @author USER MSI
 */
public class Pretest12 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        char nilaiHuruf = 'E';
        boolean statusKelulusan = false;
        
        System.out.print("Masukkan nilai akhir: ");
        double nilaiAkhir = scan.nextDouble();
        // A: Lulus jika nilai antara 70 sampai 100
        if (nilaiAkhir >= 70 && nilaiAkhir <= 100) { // A
           statusKelulusan = true;
           // B: Nilai huruf A jika > 90
           if (nilaiAkhir > 90) { // B
              nilaiHuruf = 'A'; 
           }
           // C: Nilai huruf B jika > 80
           else if (nilaiAkhir > 80) { // C
               nilaiHuruf = 'B';
           }
           // D: Nilai huruf C jika >= 70
           else if (nilaiAkhir >= 70) { // D
               nilaiHuruf = 'C';
           }
        }
        else {
            // E: Nilai huruf D jika >= 60
            if (nilaiAkhir >= 60) { // E
                nilaiHuruf = 'D';
            } else {
                nilaiHuruf = 'E'; // di bawah 60 tidak lulus
            }
        }
        System.out.println("Nilai Akhir : " + nilaiAkhir);
        System.out.println("Nilai Huruf : " + nilaiHuruf);
        System.out.println("Lulus       : " + statusKelulusan);
    }
}
