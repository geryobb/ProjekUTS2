/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;//mengimpor objek scanner
///**Soal 1
//mulai
//    deklarasi double a, b, c, x1, x2, D
//    
//    do
//        meminta a
//    while (a == 0)
//    
//    meminta b
//    meminta c
//    
//    D = (b * b) - (4 * a * c)
//    
//    if (D < 0 || a == 0)
//        tampilkan "Tidak memiliki akar real"
//    else if (D == 0)
//        x1 = -b / (2 * a)
//        tampilkan "Akarnya tuggal yakni" + x1
//    else
//        x1 = (-b + akar(D)) / (2 * a)
//        x2 = (-b - akar(D)) / (2 * a)
//        tampilkan "Akar pertama" + x1
//        tampilkan "Akar kedua" + x2
//akhir
public class Soal1 {//awal class Soal1
    public static void main(String[] args) {//awal program yang akan dijalankan
        //deklarasi variabel a, b, c, x1, x2, D sebagai double
        double a, b, c, x1, x2, D;
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        do{//lalukan pernyataan berikut ini
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel a
            System.out.print("Koefisien x2 (a): ");
            a = dante.nextDouble();
            
        } while (a==0);//selama a==0
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel b
         System.out.print("Koefisien x (b): ");
         b = dante.nextDouble();
         
         //meminta input dari pengguna kemudian menyimpannya kedalam variabel c
         System.out.print("Konstanta (c): ");
         c = dante.nextDouble();   
         
         
         D = b*b-(4*a*c);//menghitung hasil D (diskriminan)
         
         if(D<0||a==0){//apakah D<0 atau a==0?
             System.out.println("Tidak memiliki akar real");//jika benar, tampilkan "Tidak memiliki akar real"
             
         } else if (D==0){//jika salah, apakah D==0?
             x1 = -b/(2*a);//jika benar, hitunglah nilai x1
             System.out.println("Akarnya tuggal yakni"+x1);//tampilkan "Akarnya tuggal yakni"
             
         }else {//jika salah 
             x1 = (-b+Math.sqrt(D))/(2*a);//hitunglah x1
             x2 = (-b-Math.sqrt(D))/(2*a);//hitunglah x2
             System.out.println("Akar pertama "+x1);//tampilkan akar pertama
             System.out.println("Akar kedua "+x2);//tampilkan akar kedua
         }
         dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class Soal1
