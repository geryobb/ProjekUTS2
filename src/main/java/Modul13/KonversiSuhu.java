/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;
import java.util.Scanner;
/**
 *
 * @author Dante
 */
public class KonversiSuhu { //awal class KonversiSuhu
    public static void main(String[] args) { //awal program yang akan dijalankan
        
        Scanner dante = new Scanner(System.in);
        //deklarasi variabel celciusMin, celciusMax, selisih, farenheit, reahmur sebagai double dengan nilai tertentu
        double celciusMin, celciusMax, selisih, farenheit, reahmur;
        
        //meminta input suhu minimum dalam celcius dari pengguna kemudian menyimpannya kedalam variabel celciusMin
        System.out.print("Masukkan nilai suhu minimum: ");
        celciusMin = dante.nextDouble();
        
        //meminta input suhu maximum dalam celcius dari pengguna kemudian menyimpannya kedalam variabel celciusMax
        System.out.print("Masukkan nilai suhu maximum: ");
        celciusMax = dante.nextDouble();
        
        //meminta input selisih suhu dalam celcius dari pengguna kemudian menyimpannya kedalam variabel selisih
        System.out.print("Masukkan nilai selisih suhu: ");
        selisih = dante.nextDouble();
        
        System.out.println("Celcius     farenheit       reahmur");//menampilkan celcius farenheit reahmur
        
        while(celciusMin<=celciusMax){//program akan mengulangi pernyataan yang ada didalam kurawal {} selama kondisi celciusMin<=celciusMax hasilnya true
            
            reahmur = 0.8*celciusMin;//menyimpan hasil dari 0.8*celciusMin ke variabel reahmur
            farenheit = 1.8*celciusMin + 32;//menyimpan hasil 1.8*celciusMin + 32 ke variabel farenheit 
            System.out.println((int)celciusMin+"            "+(int)reahmur+"              "+(int)farenheit);//menampilkan celcius, reahmur, farenheit
            celciusMin += selisih;//inkrementasi untuk setiap perulangan/iterasi, dimana untuk setiap perulangan celcius ditambah selisih
            
        }//akhir loop while
    }//akhir program yang dijalankan
}//akhir class KonversiSuhu
