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
public class Pretest6 {
  public static void main(String[] args){
      Scanner input = new Scanner(System.in);
      String ilkom = "Jaya", himakom = "Membahana";
      
      int x = input.nextInt();
      int y = input.nextInt();
      
      String c = x < y ? ilkom : himakom;
      System.out.println(c);
  }  
}
