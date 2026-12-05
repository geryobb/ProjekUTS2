/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProjekUTS2;
import java. util.Scanner;//mengimpor objek scanner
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
            //meminta input n untuk memilih menu 
            System.out.print("Pilih menu: ");
            n = input.nextInt();
            input.nextLine();
            switch (n){
                case 1 : System.out.print("Masukkan kalimat: ");//meminta input untuk kalimat yang ingin dienkripsi
                         kalimat = input.nextLine();//menyimpan kalimat itu ke variabel kalimat
                         charKalimat = new char[kalimat.length()];//mengalokasikan array charKalimat supaya menampung jumlah elemen sebanyak panjang kalimat
                         arrayChar(kalimat, charKalimat);//memanggil metode arrayChar dengan parameter kalimat dan charKalimat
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
                            System.out.println("Anda belum menginputkan kalimat!");
                            break;
                        }
                case 3: if (kalimat.length() != 0 && kalimatEnkripsi.length != 0){//apakah panjang kalimat != 0 dan panjang kalimatEnkripsi != 0
                            dekripsi(charKalimat, key, kalimatEnkripsi);//memanggil metode dekripsi dengan parameter array charKalimat, key, array kalimatEnkripsi
                            break;//keluar dari case 3
                        } else if (kalimatEnkripsi.length == 0){//jika salah, apakah kalimatEnkripsi == 0
                            System.out.println("Anda belum mengenkripsi kalimat!");
                            break;//jika benar keluar dari case 3
                        } else {//jika salah:
                            System.out.println("Anda belum menginputkan kalimat!");
                            break;//keluar dari case 3
                        }
                case 4: if (kalimat.length() != 0 && kalimatEnkripsi.length != 0){//apakah panjang kalimat != 0 dan panjang kalimatEnkripsi != 0
                            tampilanRiwayat(kalimat, kalimatEnkripsi, key);//memanggil metode tampilanRiwayat dengan parameter kalimat, kalimatEnkripsi, key
                            break;//keluar dari case 4
                        } else if (kalimatEnkripsi.length == 0){//jika salah, apakah kalimatEnkripsi == 0
                            System.out.println("Anda belum mengenkripsi kalimat!");
                            break;//keluar dari case 4
                        } else {
                            System.out.println("Anda belum menginputkan kalimat!");
                            break;//keluar dari case 4
                        }
                case 5: System.out.println("Program berakhir, terima kasih");
                        break;//keluar dari case 5
                default: System.out.println("Pilihan anda tidak valid");
                        break;//keluar dari case default
            }
            System.out.println("");//print baris baru
        } while (n != 5);//melakukan perulangan selama n != 5
    }//akhir program yang dijalankan
    
    static void arrayChar(String kalimat, char[] arrayChar){//deklarasi metode arrayChar
        for (int i = 0; i < kalimat.length(); i++) {//melakukan perulangan sebanyak panjang kalimat
            arrayChar[i] = kalimat.charAt(i);//menyimpan char kalimat pada index ke i ke arrayChar[i]
        }
    }
    static void enkripsi(char[] charKalimat, char[] arrayEnkripsi, int key){ /* metode enkripsi dengan parameter charKalimat (kalimat asli),
                                                                                arrayEnkripsi (tempat hasil), dan key(jumlah geser) */
        key = key % 26; // mencari key, dengan key modulo(bagi) 26 (key lebih dari 26 akan di hitung kembali ke abjad awal)
        
        for (int i = 0; i < charKalimat.length; i++) { /* akan mengulangi huruf pertama (i=0) sampai  huruf terakhir, i akan bertambah setiap perulangan*/
            char huruf = charKalimat[i]; // ambil charKalimat ke-i, lalu simpan ke variabel huruf bertipe data char
            
            if (huruf >= 'A' && huruf <= 'Z'){ // jika huruf (besar) mempunyai interval lebih dari atau sama dengan 'A' sampai kurang dari  atau sama dengan 'Z'
                huruf = (char) (huruf + key); // geser huruf maju sebanyak key (huruf + key), (char) buat ngubah hasil angkanya balik jadi huruf
                if (huruf > 'Z'){ // jika huruf (besar) melebihi huruf Z 
                    huruf = (char) (huruf - 26); // huruf - 26 itu untuk mengembalikan ke awal alfabet, lalu diubah menjadi huruf memakai char
                }
             } else if (huruf  >= 'a' && huruf <= 'z'){ // jika huruf (kecil) mempunyai interval lebih dari atau sama dengan 'a' sampai kurang dari  atau sama dengan 'z'
                 huruf = (char) (huruf + key); // geser huruf maju sebanyak key (huruf + key), (char) buat ngubah hasil angkanya balik jadi huruf
                 if (huruf > 'z'){ // jika huruf (kecil) melebihi huruf z 
                     huruf = (char) (huruf - 26); // huruf - 26 itu untuk mengembalikan ke awal alfabet, lalu diubah menjadi huruf memakai char
                 } // kurawal penutup if
             } // kurawal penutup else if
            arrayEnkripsi[i] = huruf; // simpan hasil array huruf ke dalam arrayEnkrispsi ke-i (setiap huruf disimpan dalam arrayEnkripsi)
        } // kurawal penutup for
        System.out.println("Hasil enkripsi: "+ new String(arrayEnkripsi)); /* menampilkan tulisan Hasil Enkripsi: dan membuat String baru yang 
                                                                              berisi arrayEnkripsi (membuat 1 kalimat) */
    } // kurawal penutup metode enkripsi
//    static void dekripsi(char[] charKalimat, int key, char[] kalimatEnkripsi){//deklarasi metode yang menerima parameter charKalimat, key, kalimatEnkripsi
//        System.out.println("Kalimat       Key     enkripsi");//menampikan tulisan berikut
//        for (int i = 0; i < charKalimat.length; i++) {//melakukan perulangan sebanyak charKalimat.length kali
//            System.out.println(charKalimat[i]+"             "+key+"       "+kalimatEnkripsi[i]);//menampilkan setiap huruf dan hasil perubahannya
//        }
//    }
    static void dekripsi(char[] charKalimat, int key, char[] kalimatEnkripsi) {//deklarasi metode yang menerima parameter charKalimat, key, kalimatEnkripsi
        System.out.println("===== PROSES ENKRIPSI =====");
        System.out.printf("%-15s %-15s %-15s%n",
                "Kalimat", "Key", "Enkripsi");

        for (int i = 0; i < charKalimat.length; i++) {//melakukan perulangan seanyak charKalimat.length kali
            System.out.printf("%-15s %-15d %-15s%n",
                    charKalimat[i], key, kalimatEnkripsi[i]);//menampilkan huruf kalimat awal, key, dan hasil enkripsi
        }
    }
    static void tampilanRiwayat(String kalimat, char[] arrayEnkripsi, int key){ /* metode tampilkanRiwayat dengan parameter kalimat(kalimat asli), 
                                                                                   arrayEnkripsi (tempat hasil perubahan), dan key (gesernya)*/
        System.out.println("Kalimat awal: "+kalimat); // menampilkan tulisan Kalimat awal: beserta kalimatnya
        System.out.println("Key: "+key); // menampilkan tulisan Key: beserta key/geser nya
        System.out.println("Kalimat enkripsi: "+new String(arrayEnkripsi)); /* menampilkan tulisan kalimat enkripsi beserta String baru yang berisi 
                                                                               arrayEnkripsi(perubahan kalimatnya)*/
    } // kurawal penutup metode tampilanRiwayat
}//akhir class CaesarCipher
