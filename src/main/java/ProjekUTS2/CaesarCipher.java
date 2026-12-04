/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProjekUTS2;
import java. util.Scanner;
//1. Menu
//2. Pilihan 
//    1. input kata/kalimat
//    2. enkripsi (penggeseran huruf)
//    3. dekripsi/ menampilkan hasil enkrpsi
//    4. menampilkan riwayat
//    5. keluar
//3. metode
//    1. metode enkripsi
//    2. metode dekripsi
//    3. 

public class CaesarCipher {//awal class CaesarCipher
    public static void main(String[] args) {//awal program yang dijalankan
        Scanner input=new Scanner(System.in);//deklarasi objek scanner
        char[] charKalimat = new char[0];//deklarasi array charKalimat yang mengandung data bertipe char
        char[] kalimatEnkripsi = new char[0];//deklarasi array kalimatEnkripsi yang mengandung data bertipe char
        String kalimat ="";//deklarasi variabel kalimat 
        int n, key = 0;//deklarasi variabel n dan key = 0
        do{//melakukan perintah berikut:
            //menampilkan menu pilihan
            System.out.println("1. Input kalimat");
            System.out.println("2. Enkripsi");
            System.out.println("3. Dekripsi");
            System.out.println("4. Tampilkan Riwayat");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            n = input.nextInt();
            input.nextLine();
            switch (n){
                case 1 : System.out.print("Masukkan kalimat: ");//meminta input untuk kalimat yang ingin dienkripsi
                         kalimat = input.nextLine();//menyimpan kalimat itu ke variabel kalimat
                         charKalimat = new char[kalimat.length()];//mengalokasikan array charKalimat supaya menampung jumlah elemen sebanyak panjang kalimat
                         arrayChar(kalimat, charKalimat);//memanggil metode arrayChar dengan parameter kalimat dan charKalimat
                         System.out.println(charKalimat[0]);

                         break;//keluar dari case 1
                case 2: if (kalimat.length()!= 0){//apakah panjang kalimat != 0
                        do{//jika benar lakukan perintah berikut:
                            System.out.print("Masukkan key (key = jumlah pergerseran) tidak boleh negatif: ");//meminta input untuk key
                            key = input.nextInt();//menyimpan input ke variabel key
                        } while (key <= 0);//melakukan perulangan selama key <= 0 
                        kalimatEnkripsi = new char[kalimat.length()];//mengalokasikan kalimatEnkripsi untuk menampung elemen sebanyak panjang kalimat
                        enkripsi(charKalimat, kalimatEnkripsi, key);//memanggil metode enkripsi dengan menggunakan parameter array charKalimat dan array kalimatEnkripsi
                        break;//keluar dari case 2
                        } else {//jika salah, tampilkan pesan peringatan

                         break;
                case 2: if (kalimat.length()!= 0){
                        do{
                            System.out.print("Masukkan key (key = jumlah pergerseran) tidak boleh negatif: ");
                            key = input.nextInt();
                        } while (key <= 0);
                        kalimatEnkripsi = new char[kalimat.length()];
                        enkripsi(charKalimat, kalimatEnkripsi, key);
                        break;
                        } else {

                            System.out.println("Anda belum menginputkan kalimat!");
                            break;//keluar dari case 2
                        }
                case 3: dekripsi(charKalimat, key, kalimatEnkripsi);//memanggil metode dekripsi dengan parameter array charKalimat, key, array kalimatEnkripsi
                        break;//keluar dari case 3
                case 4: tampilanRiwayat(kalimat, kalimatEnkripsi, key);//memanggil metode tampilanRiwayat dengan parameter kalimat, kalimatEnkripsi, key
                        break;//keluar dari case 4
                case 5: System.out.println("Program berakhir, terima kasih");
                        break;//keluar dari case 5
                default: System.out.println("Pilihan anda tidak valid");
                        break;//keluar dari case default
            }
            System.out.println("");//print baris baru
        } while (n != 5);//melakukan perulangan selama n != 5
    }//akhir program yang dijalankan
    
    static void arrayChar(String kalimat, char[] arrayChar){
        for (int i = 0; i < kalimat.length(); i++) {
            arrayChar[i] = kalimat.charAt(i);
        }
    }
    static void enkripsi(char[] charKalimat, char[] arrayEnkripsi, int key){
        key = key % 26;
        
        for (int i = 0; i < charKalimat.length; i++) {
            char huruf = charKalimat[i];
            
            if (huruf >= 'A' && huruf <= 'Z'){
                huruf = (char) (huruf + key);
                if (huruf > 'Z'){
                    huruf = (char) (huruf - 26);
                }
             } else if (huruf  >= 'a' && huruf <= 'z'){
                 huruf = (char) (huruf + key);
                 if (huruf > 'z'){
                     huruf = (char) (huruf - 26);
                 }
             }
            arrayEnkripsi[i] = huruf;
        }
        System.out.println("Hasil enkripsi: "+ new String(arrayEnkripsi));
    }
    static void dekripsi(char[] charKalimat, int key, char[] kalimatEnkripsi){
        //menunjukkan proses menggantikan setiap charakter (huruf) pada charKalimat menjadi kalimatEnkripsi
        //bentuknya seperti contoh:
        //kalimat       key     enkripsi
        //A             2       C
        //G             2       I
        //
        //diatas hanya contoh, nanti huruf dibawah kalimat diganti dengan elemen pada array charKalimat
        //angka dibawah key diganti dengan nilai key
        //huruf dibawah enkripsi diganti dengan elemen pada array kalimatEnkripsi
        //gunakan loop untuk menampilkan semua elemen atau huruf pada array charKalimat dan kalimatEnkrpsi
    }
    static void tampilanRiwayat(String kalimat, char[] enkripsi, int key){
        //menampilkan kalimat awal, key, dan hasil enkripsi
        //penampilannya seperti ini:
        //"kalimat awal:...."
        //"Key: ...."
        //"kalimat enkripsi: ...."
    }
}
