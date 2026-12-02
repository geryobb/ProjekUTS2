/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;//mengimpor objek scanner
//Soal 3
//mulai
//    deklarasi int beratMangga, banyakMangga, manggaKe = 1, biasa = 0, unggul = 0, bagus = 0
//
//    do
//        meminta banyakMangga
//    while (banyakMangga <= 0)
//
//    do
//        meminta beratMangga
//
//        if (beratMangga < 500)
//            biasa++
//        else if (beratMangga < 750)
//            bagus++
//        else
//            unggul++
//
//        manggaKe++
//    while (manggaKe <= banyakMangga)
//
//    tampilkan "Mangga biasa: " + biasa
//    tampilkan "Mangga bagus: " + bagus
//    tampilkan "Mangga unggul: " + unggul
//akhir
public class Soal3 {//awal class Soal3
    public static void main(String[] args) {//awal program yang akan dijalankan
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel berikut sebagai int dengan nilai tertentu
        int beratMangga, banyakMangga, manggaKe=1, biasa=0, unggul=0, bagus=0;
        
        do{//lalukan pernyataan berikut ini
                
                //meminta input dari pengguna kemudian menyimpannya kedalam variabel banyakMangga
                System.out.print("Masukan banyak mangga: ");
                banyakMangga = dante.nextInt();
                
            }while(banyakMangga<=0);//selama banyakMangga<=0
        
        do{//lalukan pernyataan berikut ini
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel beratMangga
            System.out.print("Berat mangga ke-"+manggaKe+": ");
            beratMangga = dante.nextInt();
            
            if(beratMangga<500){//apakah beratMangga<500
                biasa++;//jika benar, biasa + 1
            } else if(beratMangga<750){//jika salah, apakah beratMangga<750
                bagus++;//jika benar, bagus + 1
            } else{//jika salah, unggul + 1
                unggul++;
            }
            manggaKe++;//manggaKe + 1
            
        } while(manggaKe<=banyakMangga);//selama manggaKe<=banyakMangga
        
        //menampilkan jumlah mangga untuk setiap kategori
        System.out.println("Mangga biasa: "+biasa);
        System.out.println("Mangga bagus: "+bagus);
        System.out.println("Mangga unggul:"+unggul);
        
        dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class Soal3
