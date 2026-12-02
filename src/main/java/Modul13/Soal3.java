/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;

/**
 *
 * @author Dante
 */
public class Soal3 {
    public static void main(String[] args) {
        int bilangan = 0, jumlah = 0;
        while(bilangan<=100){
            jumlah = jumlah +bilangan;
            bilangan = bilangan + 5;
        }
        System.out.println("Jumlah dari 5+10+15....+100= "+jumlah);
    }
}
