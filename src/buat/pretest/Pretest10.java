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
public class Pretest10 {
  
    public static void main(String[] args) {
        int hari = 4;
        String tipeHari;
        switch (hari) {
            case 1: case 2: case 3: case 4: case 5:
            tipeHari = "Hari Kerja";
            break;
            case 6: case 7:
                tipeHari = "Weekend";
                break;
            default:
                tipeHari = "Hari tidak valid";
        }
       System.out.println("Hari yang dipilih adalah " + tipeHari); 
    }
}
