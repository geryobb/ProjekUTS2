/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
import java.util.Scanner;//mengimpor objek scanner
//Soal 1
//Mulai
//      deklarasi int N
//      meminta N dari pengguna
//	for(i<N)
//	  for(j<N)
//	    if(i=j)
//	      tampilkan 1
//	    else 
//	      tampilkan 0
//akhir
// 
public class Soal1 {//awal class Soal1
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel N sebagai integer
        System.out.print("Masukkan N: ");
        int N = dante.nextInt();
        
        for (int i = 0; i < N; i++) {//mengulang code selama i < N
            for (int j = 0; j < N; j++) {//mengulang selama j < N
                if (j==i) {//apakah nilai j==i
                    System.out.print("1");//jika benar, tampilkan 1
                } else{//jika salah, menampilkan 0
                    System.out.print("0");
                }
            }//akhir for loop j
            System.out.println();//memberikan baris baru
        }//akhir for loop i
        dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class Soal1
