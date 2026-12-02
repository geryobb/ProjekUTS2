/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;
import java.util.Scanner;//mengimpor class java.util yang mengandung alat scanner
/**
 *
 * @author Dante
 */
public class KonversiSuhu2 {//awal class KonversiSuhu2
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //deklarasi iterasi sebagai integer dan celcius, farenheit, reahmur sebagai double
        int iterasi = 1;
        double celcius = 0, farenheit, reahmur;
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        while(iterasi<=10){//program akan mengulangi pernyataan yang ada didalam kurawal {} selama kondisi ietrasi<=10 hasilnya true
            
            //meminta input suhu dalam celcius dari pengguna kemudian menyimpannya kedalam variabel celcius
            System.out.print("Masukkan suhu celcius ke-"+iterasi+": ");
            celcius = dante.nextDouble();
            
            reahmur = 0.8*celcius;//menyimpan hasil 0.8*celcius ke variabel reahmur
            System.out.println("Konversi suhu reahmur: "+reahmur);//menampilkan suhu dalam reahmur
            
            farenheit = (1.8*celcius) + 32;//manyimpan hasil 1.8*celcius + 32 ke variabel farenheit
            System.out.println("Konversi suhu farenheit: "+farenheit);//menampilkan suhu dalam farenheit
            
            System.out.println("");//memberikan 1 baris baru untuk perulangan selanjutnya
            iterasi++;//inkrementasi untuk setiap perulangan/iterasi, dimana untuk setiap perulangan iterasi ditambah 1
            
        }//akhir loop while
    }//akhir program yang dijalankan
}//akhir class KonversiSuhu2
