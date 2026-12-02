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
public class JumlahHari {
    public static void main(String[] args) {
        //Algorotma
        //Start
        //pengguna memasukkan bulan ke dalam program
        //program menentukan jumlah hari yang ada pada bulan yang diinputkan menggunakan switch case
        //program menampilkan hasil jumlah ari pada bulan tersebut
        //End
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //meminta input bulan dari pengguna kemudian menyimpannya kedalam variabel bulan sebagai tipe data string
        System.out.print("Maukkan bulan anda: ");
        String bulan = dante.nextLine();
        
        //Percabangan menggunakan switch case dengan kondisi atau ekspresi boolean variabel bulan
        switch (bulan){
            //apakah nilai variabel bulan = "Januari", "Febuari", dst
            case "Januari":
            case "Maret":
            case "Mei":
            case "Juli":
            case "Agustus":
            case "Oktober":
            case "Desember":
                            System.out.println("Bulan tersebut memiliki: 31 hari"); //jika benar, tampilkan "Bulan tersebut memiliki: 31 hari"
                            break;//selesaikan percabangan
                            
            case "April":
            case "Juni":
            case "September":
            case "November":
                            System.out.println("Bulan tersebut memiliki: 30 hari");//jika benar, tampilkan "Bulan tersebut memiliki: 30 hari"
                            break;//selesaikan percabangan
                            
            case "Febuari": System.out.println("Bulan tersebut memiliki: 28 hari");//jika benar, tampilkan "Bulan tersebut memiliki: 28 hari"
                            break;//selesaikan percabangan
                            
            default: System.out.println("Invalid bulan");//percabangan jika input tidak sesuai dengan kondisi atau kriteria bulan yang ada
            break;//selesaikan percabangan
        }                      
    }//akhir program yang dijalankan
}//akhir program JumlahHari
