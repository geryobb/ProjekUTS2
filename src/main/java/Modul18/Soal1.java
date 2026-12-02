/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
import java.util.Scanner;//mengimpor objek scanner 
/**
 *
 * @author ASV
 */
public class Soal1 {//awal class Soal1
    public static void main(String[] args) {//awal program yang dijalankan
        
        Scanner dante = new Scanner(System.in);//deklarasi scanner
        int[] original = new int[5];//deklarasi untuk membuat array original dengan 5 elemen
        int[] copy = new int[5];//deklarasi untuk membuat array copy dengan 5 elemen
        
        //menginput nilai array original
        System.out.println("Masukkan 5 data anda:");
        for(int i = 0; i < 5; i++){//melakukan perulangan sebanyak 5 kali
            System.out.print("Data elemen ke-"+i+": ");//meminta input nilai
            original[i]= dante.nextInt();//menyimpan input ke index ke-i pada array original
        }
        
        //mengcopy nilai array original ke array copy
        for(int i = 0; i < 5; i++){//melakukan perulangan sebanyak 5 kali
            copy[i] = original[i];//menyimpan nilai index ke-i pada array original ke index ke-i pada array copy
        }

        
        //menampilkan array original
        System.out.println("Array original: ");
        for (int i = 0; i < 5; i++) {//melakukan perulangan sebanyak 5 kali
            System.out.println(original[i]);//menampilkan nilai array original pada index ke-i
        }
        
        //menampilkan array copy
        System.out.println("Array copy: ");
        for (int i = 0; i < 5; i++) {//melakukan perulangan sebanyak 5 kali
            System.out.println(copy[i]);//menampilkan nilai array copy pada index ke-i
        }
    }//akhir program yang dijalankan
}//akhir class Soal1
