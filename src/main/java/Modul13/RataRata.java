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
public class RataRata{ //awal class RataRata
    public static void main(String[] args) {//awal program yang akan dijalankan
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel inkremen, banyakData sebagai integer dengan nilai tertentu dan deklarasi bilangan, ratarata, jumlah sebagai double
        int inkremen = 1;
        int banyakData;
        double bilangan=0, ratarata, jumlah=0;
        
        //meminta input banyak data dari pengguna kemudian menyimpannya kedalam variabel banyakData
        System.out.print("Banyak data: ");
        banyakData = dante.nextInt();
        
        while(inkremen<=banyakData){//program akan mengulangi pernyataan yang ada didalam kurawal {} selama kondisi inkremen<=banyakData hasilnya true
            
            //meminta input bilangan dari pengguna kemudian menyimpannya kedalam variabel bilangan
            System.out.print("Data ke "+inkremen+": ");
            bilangan = dante.nextDouble();
            
            jumlah = jumlah+bilangan;//menyimpan hasil jumlah+bilangan kedalam variabel jumlah
            inkremen++;//inkrementasi untuk setiap perulangan/iterasi, dimana untuk setiap perulangan inkremen ditambah 1
            
        }//akhir loop while
        
        System.out.println("Rata-rata data adalah = "+jumlah/banyakData);//menampilkan hasil rata-rata yang didapatkan dari jumlah/banyakData
    }//akhir program yang dijalankan
}//akhir class RataRata
