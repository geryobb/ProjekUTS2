/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
import java.util.Scanner;//mengimpor objek scanner
//Soal 1
//mulai
//	deklarasi double tahanan, rt
//	deklarasi string jenisRangkaian
//	deklarasi int banyakTahanan
//	meminta jenisRangkaian
//	meminta banyakTahanan
//	if(jenisRangkaian==paralel)
//		for(int i = 0; i<banyakTahanan;i++)
//			meminta tahanan
//			rt += tahanan
//	else
//		for(int i = 0; i<banyakTahanan;i++)
//			meminta tahanan
//			rt += 1/tahanan
//	tampilkan rt
//akhir

public class TahananFor {//awal class TahananFor
    public static void main(String[] args) {//awal program yang akan dijalankan
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel berikut:
        double tahanan, rt=0;
        String jenisRangkaian;
        int banyakTahanan;
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel jenisRangkaian
        System.out.print("Jenis rangkaian: ");
        jenisRangkaian = dante.nextLine();
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel banyakTahanan
        System.out.print("Banyak Tahanan: ");
        banyakTahanan = dante.nextInt();
        
        switch (jenisRangkaian){//akan menggunakan jenisRangkaian sebagai kondisi boolean 
            case "seri": System.out.println("seri");//jika jenisRangkaian=="seri"
                         for(int i = 0; i<banyakTahanan;i++){//perulangan selama i<banyakTahanan
                             
                             //meminta input dari pengguna kemudian menyimpannya kedalam variabel tahanan
                             System.out.print("Tahanan: ");
                             tahanan = dante.nextDouble();
                             rt = rt + tahanan;//menghitung total tahanan (rt)
                         }//akhir perulangan
                         break;//mengakhiri case "seri"
                         
            case "paralel":System.out.println("paralel");//jika jenisRangkaian=="paralel"
                           for(int i = 0; i<banyakTahanan; i++){//perulangan selama i<banyakTahanan
                               
                               //meminta input dari pengguna kemudian menyimpannya kedalam variabel tahanan
                               System.out.print("Tahanan: ");
                               tahanan = dante.nextDouble();
                               rt = rt + 1/tahanan;//menghitung total tahanan (rt)
                           }//akhir perulangan
                           
                            break;//mengakhiri case "paralel"
                            
            default: System.out.println("error");//pilihan ketika tidak ada case atau ekspresi boolean yang sesuai
                     break;//mengakhiri default
        }
        
        System.out.println("Rt = "+rt);//menampilkan hasil total tahanan
        dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class TahananFor
