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

public class CaesarCipher {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        char[] charKalimat = new char[0];
        char[] kalimatEnkripsi = new char[0];
        String kalimat ="";
        int n, key = 0;
        do{
            System.out.println("1. Input kalimat");
            System.out.println("2. Enkripsi");
            System.out.println("3. Dekripsi");
            System.out.println("4. Tampilkan Riwayat");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            n = input.nextInt();
            input.nextLine();
            switch (n){
                case 1 : System.out.print("Masukkan kalimat: ");
                         kalimat = input.nextLine();
                         charKalimat = new char[kalimat.length()];
                         arrayChar(kalimat, charKalimat);
                         System.out.println(charKalimat[0]);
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
                            break;
                        }
                case 3: dekripsi(charKalimat, key, kalimatEnkripsi);
                        break;
                case 4: tampilanRiwayat(kalimat, kalimatEnkripsi, key);
                        break;
                case 5: System.out.println("Program berakhir, terima kasih");
                        break;
                default: System.out.println("Pilihan anda tidak valid");
                        break;
            }
            System.out.println("");
        } while (n != 5);  
    }
    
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
