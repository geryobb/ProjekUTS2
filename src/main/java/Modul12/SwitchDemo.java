/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul12;
import java.util.Scanner;//mengimpor class java.util yang mengandung alat scanner
/**
 *
 * @author Dante
 */
public class SwitchDemo {//awal dari kelas SwitchDemo
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //Algoritma
        //Start
        //pengguna memasukkan bulan (dalam nomor) ke program melalui keyboard
        //program mengklasifikasi nomor bulan ke nama asli bulan (bulan 1 = January) dst. menggunakan switch case
        //program menampilkan "invalid month" jika nomor bulan yang dimasukkan (bulan 1, bulan 2, dst) berupa negatif atau lebih dari 12
        //program menampilkan hasilnya
        //End
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //meminta input month dari pengguna kemudian menyimpannya kedalam variabel month yang bertipe data integer
        System.out.println("Masukkan nomor: ");
        int month= dante.nextInt();
        
        //deklarasi variabel monthString sebagai tipe data string
        String monthString;
        
        //Percabangan menggunakan switch case dengan kondisi atau ekspresi boolean variabel month
        switch (month){
            
            //apakah nilai variabel month = 1
            case 1: monthString = "January";//jika benar maka simpan "January" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 2
            case 2: monthString = " February ";//jika benar maka simpan "February" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 3
            case 3: monthString = " March ";//jika benar maka simpan "March" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 4
            case 4: monthString = " April ";//jika benar maka simpan "April" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 5
            case 5: monthString = " May ";//jika benar maka simpan "May" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 6
            case 6: monthString = " June ";//jika benar maka simpan "June" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 7
            case 7: monthString = " July ";//jika benar maka simpan "July" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 8
            case 8: monthString = " August ";//jika benar maka simpan "August" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 9
            case 9: monthString= "September";//jika benar maka simpan "September" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 10
            case 10: monthString= "October";//jika benar maka simpan "October" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 11
            case 11: monthString="November";//jika benar maka simpan "November" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = 12
            case 12: monthString="December";//jika benar maka simpan "December" ke dalam variabel monthString
            break;//selesaikan percabangan 
            
            //apakah nilai variabel month = nilai tidak valid seperti 13 atau negatif
            default: monthString="Invalid month";//jika benar maka simpan "Invalid month" ke dalam variabel monthString
            break;//selesaikan percabangan
            
        }
        System.out.println(monthString);//menampilkan variabel monthString
    } //akhir program yang dijalankan
}//akhir program SwitchDemo
