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
public class GajiPokok {//awal program GajiPokok
    public static void main(String[] args) {//awal program yang akan dijalankan
    //Algoritma
    //Start 
    //pengguna memasukkan golongan kerja, masa kerja, dan gaji pokok 
    //program menentukan gaji bonus berdasarkan golongan kemudian masa kerjanya (menggunakan switch case untuk cek golongan kemudian cek masa kerja dengan if-else
    //perhitungan gaji bonus = gaji pokok+ (gaji pokok * presentase)
    //jika input pengguna tidak valid maka tampilkan "informasi anda tidak valid"
    //End
        
        //deklarasi variabel golongan, masaKerja, gajiPokok sebagai tipe data integer dan variabel gajiBonus sebagai tipe data double
        int golongan = 0; 
        int masaKerja = 0;
        int gajiPokok = 0;
        double gajiBonus = 0;
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //meminta input golongan dari pengguna kemudian menyimpannya kedalam variabel golongan
        System.out.println("Masukkan golongan: ");
        golongan = dante.nextInt();
        
        //meminta input masa kerja dari pengguna kemudian menyimpannya kedalam variabel masaKerja
        System.out.println("Masukkan massa kerja: ");
        masaKerja = dante.nextInt();
        
        //meminta input gaji pokok dari pengguna kemudian menyimpannya kedalam variabel gajiPokok
        System.out.println("Masukkan gaji anda: ");
        gajiPokok = dante.nextInt();
        
         //Percabangan menggunakan switch case dengan kondisi atau ekspresi boolean variabel golongan
        switch (golongan){
            //Apakah variabel golongan = 1
            case 1: if (masaKerja<=10){//jika benar, apakah masa kerja kurang dari atau sama dengan 10
                gajiBonus = gajiPokok+(gajiPokok*0.5);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.5 ke variabel gajiBonus
                
            } else if (masaKerja<=20){//jika salah, apakah masa kerja kurang dari atau sama dengan 20
                gajiBonus = gajiPokok+(gajiPokok*0.6);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.6 ke variabel gajiBonus
                
            } else {//jika salah, maka simpan hasil dari gajiPokok + gajiPokok * 0.7 ke variabel gajiBonus
                gajiBonus = gajiPokok+(gajiPokok*0.7);
                
            }
            break;//selesaikan percabangan 
            
            //Apakah variabel golongan = 2
            case 2: if (masaKerja<=10){//jika benar, apakah masa kerja kurang dari atau sama dengan 10
                gajiBonus = gajiBonus+(gajiPokok*0.6);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.6 ke variabel gajiBonus
                
            } else if (masaKerja<=20){//jika salah, apakah masa kerja kurang dari atau sama dengan 20
                gajiBonus = gajiPokok+(gajiPokok*0.7);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.7 ke variabel gajiBonus
                
            } else {//jika salah, maka simpan hasil dari gajiPokok + gajiPokok * 0.8 ke variabel gajiBonus
                gajiBonus = gajiPokok+(gajiPokok*0.8);
            }
            break;//selesaikan percabangan 
            
            //Apakah variabel golongan = 3
            case 3: if (masaKerja<=10){//jika benar, apakah masa kerja kurang dari atau sama dengan 10
                gajiBonus = gajiBonus+(gajiPokok*0.7);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.7 ke variabel gajiBonus
                
            } else if (masaKerja<=20){//jika salah, apakah masa kerja kurang dari atau sama dengan 20
                gajiBonus = gajiPokok+(gajiPokok*0.8);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.8 ke variabel gajiBonus
                
            } else {//jika salah, maka simpan hasil dari gajiPokok + gajiPokok * 0.9 ke variabel gajiBonus
                gajiBonus = gajiPokok+(gajiPokok*0.9);
            }
            break;//selesaikan percabangan 
            
            //Apakah variabel golongan = 4
            case 4: if (masaKerja<=10){//jika benar, apakah masa kerja kurang dari atau sama dengan 10
                gajiBonus = gajiPokok+(gajiPokok*0.8);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.8 ke variabel gajiBonus
                
            } else if (masaKerja<=20){//jika salah, apakah masa kerja kurang dari atau sama dengan 20
                gajiBonus = gajiPokok+(gajiPokok*0.9);//jika benar, maka simpan hasil gajiPokok + gajiPokok * 0.9 ke variabel gajiBonus
                
            } else {//jika salah, maka simpan hasil dari gajiPokok + gajiPokok * 1.0 ke variabel gajiBonus
                gajiBonus = gajiPokok+(gajiPokok*1.0);
            }
            break;//selesaikan percabangan 
            
            default: System.out.println("input anda tidak valid");/*jika input golongan tidak valid (tidak sesuai golongan 1-4) maka tampilkan 
                                                                "input anda tidak valid"*/
        }
        System.out.println("Gaji anda: "+gajiBonus);//tampilkan "Gaji anda: " dan hasil gajiBonus
    }//akhir program yang dijalankan
}//akhir program GajiPokok
