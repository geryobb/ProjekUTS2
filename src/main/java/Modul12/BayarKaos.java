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
public class BayarKaos {//awal program BayarKaos
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //Algoritma
        //Start
        //pengguna memasukkan ukuran baju yang dibeli dan jumlah baju dengan ukuran tertentu yang dibeli
        //program menggolongkan pembelian kita berdasarkan ukuran baju yang kita beli menggunakan switch case
        //program menentukan harga yang harus dibayar = jumlah kaos * harga untuk ukuran tersebut
        //program menampilka harga yang harus dibayar
        //End
        
        //deklarasi variabel jumlahKaos, hargaBayar sebagai tipe data integer dan variabel ukuran sebagai tipe data string
        int jumlahKaos;
        int hargaBayar;
        String ukuran;
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //meminta input ukuran baju yang dibei dari pengguna kemudian menyimpannya kedalam variabel ukuran
        System.out.print("Apa ukuran kaos yang anda beli ; ");
        ukuran = dante.nextLine();
        
        //meminta input jumlah kaos yang beli dari pengguna kemudian menyimpannya kedalam variabel jumlahKaos
        System.out.print("Berapa jumlah kaos yang anda beli: ");
        jumlahKaos = dante.nextInt();
        
        //Percabangan menggunakan switch case dengan kondisi atau ekspresi boolean variabel ukuran
        switch (ukuran){
            
            //apakah variabel ukuran = "S"
            case "S": hargaBayar= jumlahKaos*30000;//jika benar maka menyimpan hasil dari jumlahKaos*30.000 kedalam variabel hargaBayar
            break;//selesaikan percabangan 
            
            //apakah variabel ukuran = "M"
            case "M": hargaBayar = jumlahKaos*38000;//jika benar maka menyimpan hasil dari jumlahKaos*38.000 kedalam variabel hargaBayar
            break;//selesaikan percabangan 
            
            //apakah variabel ukuran = "L"
            case "L": hargaBayar = jumlahKaos*45000;//jika benar maka menyimpan hasil dari jumlahKaos*45.000 kedalam variabel hargaBayar
            break;//selesaikan percabangan
            
            //apakah variabel ukuran = "XL"
            case "XL": hargaBayar = jumlahKaos*50000;//jika benar maka menyimpan hasil dari jumlahKaos*50.000 kedalam variabel hargaBayar
            break;//selesaikan percabangan
            
            //apakah variabel ukuran = "XXL"
            case "XXL": hargaBayar= jumlahKaos*60000;//jika benar maka menyimpan hasil dari jumlahKaos*60.000 kedalam variabel hargaBayar
            break;//selesaikan percabangan 
            
            //jika variabel ukuran tidak sama dengan ukuran baju yang diperhitungkan maka simpan nilai 0 ke variabel hargaBayar
            default: System.out.println("Invalid ukuran");
                     hargaBayar=0;
        }
        System.out.println("Harga akhir yang harus dibayar ; "+ hargaBayar);//menampilkan "Harga akhir yang harus dibayar ; " beserta hargaBayar
    }//akhir program yang dijalankan
}//akhir program BayarKaos
