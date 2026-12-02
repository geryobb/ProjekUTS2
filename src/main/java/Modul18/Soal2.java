/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
import java.util.Scanner;//mengimpor objek scanner
public class Soal2 {//awal class Soal2
    public static void main(String[] args) {//awal program yang dijalankan
        
        //mengimplementasi scanner dan mendeklarasi variabel dan array sebanyak 5 elemen berikut:
        Scanner dante = new Scanner(System.in);
        int min;
        int max;
        int[] jeni = new int[5];//deklarasi untuk membuaat array yang emiliki 5 elemen
        
        //menginputkan nilai pada array jeni
        System.out.println("Masukkan 5 nilai array: ");
        for (int i = 0, n = jeni.length; i < n; i++) {//melakukan perulangan sebanyak panjang array jeni
            jeni[i] = dante.nextInt();
        }
        
        int jumlahElemen = jeni.length;//mendeklarasi dan inisialisasi variabel jumlahelemen dengan panjang array jeni
        System.out.println("jumlah elemen pada array jeni adalah: "+jumlahElemen);//menampilkan panjang array jeni
        
        double rataRata = average(jeni,jumlahElemen);//memanggil metode average dengan parameter jeni dan jumlahElemen
        System.out.println("Rata-rata: "+rataRata);//menampilkan rata-rata
        
        min = jeni[0];//menginisialisasi min dengan nilai pada index ke-0 pada array jeni
        max = jeni[0];//menginisialisasi max dengan nilai pada index ke-0 pada array jeni
        
        for (int i = 0; i < jumlahElemen; i++) {//melakukan perulangan sebanyak jumlahElemen
            if (min > jeni[i]) {//apakah min > elemen ke-i pada array jeni
                min = jeni[i];//jika benar, maka min = nilai elemen ke-i pada array jeni 
            }
            if (max < jeni[i]){//apakah max < elemen ke-i pada array jeni
                max = jeni[i];//jika benar, maka max = nilai elemen ke-i pada array jeni
            }
        }
        
        System.out.println("nilai tertinggi = "+ max);//menampilkan max
        System.out.println("nilai terendah = "+ min);//menampilkan min
        
    }//akhir program yang dijalankan
    
    static double average(int[] array, int n){//deklarasi metode yang mengembalikan nilai double dan menerima parameter array dan n
        double total =0;//deklarasi dan inisialisasi total = 0
        for (int i = 0; i < n; i++) {//melakukan perulangan sebanyak n kali
            total += array[i];//rumus total nilai ( total = total + array[i])
        }
        double average = total/n;//rumus menghitung rata-rata
        return average;//mengembalikan hasil rata-rata
    }
}//akhir class Soal2
