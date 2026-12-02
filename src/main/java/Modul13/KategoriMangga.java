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
public class KategoriMangga {//awal class KategoriMangga
    public static void main(String[] args) {//awal program yang akan dijalankan
        int iterasi = 1, berat = 0, kecil = 0, sedang = 0, besar = 0;
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        while(iterasi<=10){//program akan mengulangi pernyataan yang ada didalam kurawal {} selama kondisi iterasi<=10 hasilnya true
            
            //meminta input suhu dalam celcius dari pengguna kemudian menyimpannya kedalam variabel
            System.out.print("Berat mangga ke- "+iterasi+" ");
            berat = dante.nextInt();
            
            if (berat<200){//apakah berat<200
                kecil++;//jika benar, tambahkan variabel kecil dengan 1
                
            } else if(berat<600){//jika salah, apakah berat<600
                sedang++;//jika benar, tambahkan variabel sedang dengan 1
                
            } else {//jika salah, ta,bahkan variabel besar dengan 1
                besar++;
            }
            iterasi++;//inkrementasi untuk setiap perulangan/iterasi, dimana untuk setiap perulangan iterasi ditambah 1
        }//akhir loop while
        
        System.out.println("Dari 10 mangga yang ditimbang");//menampilkan "Dari 10 mangga yang ditimbang"
        System.out.println("Kecil   : "+kecil);//menampilkan jumlah mangga berukuran kecil
        System.out.println("Sedang  : "+sedang);//menampilkan jumlah mangga berukuran sedang
        System.out.println("Besar   : "+besar);//menampilkan jumlah mangga berukuran besar
        
    }//akhir program yang dijalankan
}//akhir class KategoriMangga
