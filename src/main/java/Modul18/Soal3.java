/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
import java.util.Scanner;//mengimpor objek scanner
public class Soal3 {//awal class Soal3 
    public static void main(String[] args) {//awal program yang akan dijalankan
        //deklarasi scanner
        Scanner dante = new Scanner(System.in);
        //meminta input untuk variabel N
        System.out.print("Berapa banyak data yang diinginkan: ");
        int N = dante.nextInt();
        //deklarasi array numbers untuk menyimpan data bertipe double dan sebanyak N
        double[] numbers = new double[N];
        //deklarasi variabel max dan min
        double max;
        double min;
        
        //menginputkan data ke array numbers
        System.out.println("Masukkan data yang diinginkan: ");
        for (int i = 0; i < N; i++) {//melakukan perulangan sebanyak N kali
            numbers[i] = dante.nextDouble();
        }
        
        System.out.println("Panjang elemen pada array adalah: "+N);//menampilkan panjang array
        
        double rataRata = average(numbers,N);//memanggil metode average dengan parameter array numbers dan N
        System.out.println("Raa-rata adalah: "+rataRata);//menampilkan rata-rata
        
        //menginisialisasi min dan max dengan elemen ke-0 pada array numbers
        min = numbers[0];
        max = numbers[0];
        
        for (int i = 0; i < N; i++) {//melakukan perulangan sebanyak N kali
            if (min > numbers[i]){//apakah min < elemen ke-i pada array numbers 
                min = numbers[i];//jika benar, min = elemen ke-i pada array numers
            }
            if (max < numbers[i]){//apakah max > elemen ke-i pada array numers
                max = numbers[i];//jika benar, max = elemen ke-i pada array numers
            }
        }
        
        System.out.println("Nilai tertinggi: "+max);//menampilkan max
        System.out.println("Nilai terendah: "+min);//menampilkan min
        
    }//akhir program yang dijalankan
    
    static double average(double[] array, int n){//deklarasi metode yang mengembalikan nilai double dan menerima parameter array dan n
        double total = 0;//deklarasi dan inisialisasi total = 0
        for (int i = 0; i < n; i++) {//melakukan perulangan sebanyak n kali
            total += array[i];//rumus total nilai ( total = total + array[i])
        }
        double average = total/n;//rumus menghitung rata-rata
        return average;//mengembalikan hasil rata-rata
    }
    
}//akhir class Soal3
