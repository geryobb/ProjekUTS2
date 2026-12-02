/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;//mengimpor objek scanner
//Soal 2
//mulai
//    deklarasi double uts1, uts2, uas, nilaiTotal
//
//    do
//        meminta uts1
//    while (uts1 < 0)
//
//    do
//        meminta uts2
//    while (uts2 < 0)
//
//    do
//        meminta uas
//    while (uas < 0)
//
//    nilaiTotal = (uts1 * 0.3) + (uts2 * 0.3) + (uas * 0.4)
//    tampilkan "Nilai total: " + nilaiTotal
//
//    if (nilaiTotal >= 80)
//        tampilkan "A"
//    else if (nilaiTotal >= 65)
//        tampilkan "B"
//    else if (nilaiTotal >= 55)
//        tampilkan "C"
//    else if (nilaiTotal >= 50)
//        tampilkan "D"
//    else
//        tampilkan "E"
//akhir

public class Soal2 {//awal class Soal2
    public static void main(String[] args) {//awal program yang akan dijalankan
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel berikut sebagai double
        double uts1, uts2, uas, nilaiTotal;
        
        do {//lalukan pernyataan berikut ini
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel uts1
            System.out.print("Masukkan nilai uts1: ");
            uts1 = dante.nextDouble();
            
        } while(uts1<0);//selama nilai uts1<0
        
        do{//lalukan pernyataan berikut ini
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel uts2
            System.out.print("Masukkan nilai uts2: ");
            uts2 = dante.nextDouble();
            
        } while(uts2<0);//selama nilai uts2<0
        
        do{//lalukan pernyataan berikut ini
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel uas
            System.out.print("Masukkan nilai uas: ");
            uas = dante.nextDouble();
            
        } while (uas<0);//selama nilai uas<0
        
        nilaiTotal = (uts1*0.3)+(uts2*0.3)+(uas*0.4);//menghitung nilai total
        System.out.println("Nilai total: "+nilaiTotal);//menampilkan nilai total
        
        if (nilaiTotal>=80){//apaka nilaiTotal>=80
            System.out.println("A");//jika benar, tampilkan A
        } else if (nilaiTotal>=65){//jika salah, apakah nilaiTotal>=65
            System.out.println("B");//jika benar, tampilkan B
        } else if (nilaiTotal>=55){//jika salah, apakah nilaiTotal>=55
            System.out.println("C");//jika benar, tampilkan C
        } else if (nilaiTotal>=50){//jika salah, apakah nilaiTotal>=50
            System.out.println("D");//jika benar, tampilkan D
        } else {//jika salah tampilkan E
            System.out.println("E");
        }
        
        dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class Soal2
