/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buat.pretest;

/**
 *
 * @author USER MSI
 */
public class Pretest8 {
    public static void main(String[] args){
        
        int a = 0,
                b = a + 1;
        System.out.print("COMPILE: ");
        if (++a == b--) {
            System.out.println("SUKSES");
        } else {
            System.out.println("ERROR");
      }       
    }
}
