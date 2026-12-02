/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17;
import java.util.Scanner;//mengimpor objek scanner
public class Soal1 {//awal class Soal1
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //deklarasi dan inisiasi variabel berikut:
        int n=0, r=0;
        long kombinasi;
        
        do{//melakukan perintah berikut:
            n = bacaInput("Masukkan nilai n: ");//meminta nilai n menggunakan method bacaInput()
            r = bacaInput("Masukkan nilai r: ");//meminta nilai r menggunakan method bacaInput()
            if (n < r){//apakah n < r
                System.out.println("Nilai n tidak bisa lebih kecil dari nilai r!");//jika benar, tampilan peringatan tersebut
            }
        } while (n < r);//selama n < r
        

        //menghitung dan menampilkan kombinasi
        kombinasi = faktorial(n)/(faktorial(n-r)*faktorial(r));
        System.out.print("Jumlah kombinasi adalah: "+kombinasi);
        
    }//akhir program yang dijalankan
    
    //method faktorial mengembalikan nilai bertipe long dan menerima parameter x
    static long faktorial(int x){
        long hasilFaktorial = 1;//deklarasi dan inisialisasi variabel hasilFaktorial
        if(x == 0){//apakah nilai x == 0
            return 1;//jika benar, mengembalikan nilai 1
        } else {//jika salah:
            for (int i = 1; i <= x; i++) {//melakukan perulangan sebayak x kali
                hasilFaktorial = hasilFaktorial*i;//rumus menghitung faktorial
            }
        }
        return hasilFaktorial;//mengembalikan nilai pada variabel hasilFaktorial
    }
    
    //method bacaInput mengembalikan nilai bertipe int dan menerima parameter word
    static int bacaInput(String word){
        Scanner dante = new Scanner(System.in);//mengimplementasikan scanner
        int input;//deklarasi variabel input
        do{//melakukan perintah berikut:
            //meminta nilai untuk mengisi variabel input
            System.out.print(word);
            input = dante.nextInt();
            if (input < 0){//apakah nilai input < 0
                System.out.println("input tidak boleh negatif");//jika benar, tampilkan peringatan berikut
            }
        } while (input < 0);//selama input < 0
        return input;//mengembalikan nilai dalam variabel input
    }
}//akhir class Soal1
