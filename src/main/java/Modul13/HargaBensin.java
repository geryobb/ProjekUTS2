/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul13;

/**
 *
 * @author Dante
 */
public class HargaBensin {//awal class HargaBensin
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //deklarasi variabel liter, hargaPerLiter, harga sebagai integer
        int liter = 1;
        int hargaPerLiter = 6500;
        int harga=0;
        
        //menampilkan hal berikut supaya output sesuai dengan soal
        System.out.println("Harga per liter Rp" + hargaPerLiter);
        System.out.println("Jumlah liter        Harga(Rp)");
        System.out.println("=============================");
         
        while(liter<=20){//program akan mengulangi pernyataan yang ada didalam kurawal {} selama kondisi liter<=20 hasilnya true
            harga = hargaPerLiter*liter;//menyimpan hasil hargaPerLiter*liter ke variabel harga
            
            System.out.println(liter+"      "+harga);//menampilkan liter dan harga
            liter++;//inkrementasi untuk setiap perulangan/iterasi, dimana untuk setiap perulangan inkremen ditambah 1
        }//akhir loop while
        System.out.println("=============================");
    }//akhir program yang dijalankan
}//akhir class HargaBensin
