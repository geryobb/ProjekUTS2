/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
import java.util.Scanner;//mengimpor objek scanner
//Soal 4
//mulai
//    deklarasi double usia, standarDeviasi = 0, varians = 0, rataRata = 0, totalUsia = 0, totalUsia2 = 0
//    deklarasi int banyakData = 0
//    deklarasi string pilihan
//
//    do
//        tampilkan "Menu: "
//        tampilkan "Memasukkan data usia"
//        tampilkan "Rata-rata"
//        tampilkan "Standart deviasi"
//        tampilkan "Diagram batang"
//        tampilkan "Keluar"
//
//        meminta pilihan
//
//        if (pilihan == "memasukkan data usia")
//            do
//                meminta banyakData
//                if (banyakData < 0)
//                    tampilkan "ERROR"
//            while (banyakData < 0)
//
//            for (int i = 1; i <= banyakData; i++)
//                meminta usia
//
//                if (usia <= 20) underEqual20++
//                else if (usia <= 40) underEqual40++
//                else if (usia <= 60) underEqual60++
//                else if (usia <= 80) underEqual80++
//                else underEqual100++
//
//                totalUsia += usia
//                totalUsia2 += (usia * usia)
//            }
//        }
//        else if (pilihan == "rata-rata")
//            rataRata = totalUsia / banyakData
//            tampilkan "Rata-rata: " + rataRata
//        }
//        else if (pilihan == "standart deviasi")
//            varians = (totalUsia2 - (banyakData * rataRata * rataRata)) / banyakData
//            standarDeviasi = akar(varians)
//            tampilkan "Standart deviasi: " + standarDeviasi
//        }
//        else if (pilihan == "diagram batang")
//            tampilkan "Distribusi usia penduduk:"
//            tampilkan "0-20: "; cetakBintang(underEqual20)
//            tampilkan "21-40: "; cetakBintang(underEqual40)
//            tampilkan "41-60: "; cetakBintang(underEqual60)
//            tampilkan "61-80: "; cetakBintang(underEqual80)
//            tampilkan "81-100: "; cetakBintang(underEqual100)
//        }
//
//    while (pilihan != "keluar")
//akhir
public class Soal4 {//awal class Soal4
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel berikut:
        double usia, standarDeviasi=0, varians=0, rataRata=0, totalUsia2=0,totalUsia=0;
        double underEqual20=0, underEqual40=0, underEqual60=0, underEqual80=0, underEqual100=0;
        int banyakData=0;
        String pilihan;
       do{//lakukan pernyataan berikut:
           //menampilkan Menu
           System.out.println("Menu: ");
           System.out.println("");
           System.out.println("Memasukkan data usia");
           System.out.println("Rata-rata");
           System.out.println("Standart deviasi");
           System.out.println("Diagram batang");
           System.out.println("Keluar");
           
           //meminta input dari pengguna kemudian menyimpannya kedalam variabel pilihan
           System.out.print("Apa yang anda cari: ");
           pilihan = dante.nextLine();
           
           if(pilihan.toLowerCase().equals("masukkan data usia")){//apakah pilihan = "masukkan data usia", jika benar jalankan code berikut:
               do{//lakukan code pernyataan berikut:
                   
                   //meminta input dari pengguna kemudian menyimpannya kedalam variabel banyakData
                   System.out.print("Masukkan jumlah usia penduduk: ");
                   banyakData = dante.nextInt();
                   
                   if (banyakData < 0){//apakah banyakData < 0
                       System.out.println("ERROR. Jumlah usia penduduk harus berupa bilangan bulat positif!");//jika benar, tampilkan error message
                   }
               } while (banyakData<0);//melakukan perulangan selama banyakData < 0
               
               //selama i <= banyakData, meminta input dari pengguna kemudian menyimpannya kedalam variabel usia
               for (int i = 1; i <= banyakData; i++) {
                   System.out.print("Usia penduduk ke-"+i+": ");
                   usia = dante.nextDouble();
                   
                   if(usia<=20){//apakah usia<=20
                        underEqual20++;//jika benar, underEqual20 + 1
                    } else if(usia<=40){//jika salah, apakah usia<=40
                        underEqual40++;//jika benar, underEqual40 + 1
                    } else if (usia<=60){//jika salah, apakah usia<=60
                        underEqual60++;//jika benar, underEqual60 + 1
                    } else if (usia<=80){//jika salah, apakah usia<=80
                        underEqual80++;//jika benar, underEqual80 + 1
                    } else {//jika salah, underEqual100 + 1
                        underEqual100++;
                    }
                   
                   totalUsia += usia;//totalUsia = jumlah semua usia
                   totalUsia2 += usia*usia;//totalUsia2 = jumlah semua usia^2 (kuadrat)
               }
               dante.nextLine();//menerima \n dari input nextDouble()
           }
           
           if(pilihan.toLowerCase().equals("rata-rata")){//apakah pilihan = "rata-rata"
               rataRata = totalUsia/banyakData;//menghitung rata-rata
               System.out.println("Rata-rata: "+rataRata);//menampilkan rata-rata
               System.out.println();//memberikan spasi baris selanjutnya untuk menu berikutnya
           }
           
           if(pilihan.toLowerCase().equals("standart deviasi")){//apakah pilihan = "standart deviasi"
               varians = ((totalUsia2)-(banyakData*rataRata*rataRata))/banyakData;//menghitung varians
               standarDeviasi = Math.sqrt(varians);//menghitung standar deviasi
               System.out.println("Standart deviasi: "+standarDeviasi);//menampilkan standart deviasi
               System.out.println();//memberikan spasi baris selanjutnya untuk menu berikutnya
           }
           if(pilihan.toLowerCase().equals("diagram batang")){//apakah pilihan = "dagram batang"
                System.out.println("Distribusi usia penduduk di atas adalah: ");//menampilkan "Distribusi usia penduduk di atas adalah: "
        
                //tampilkan "0-20"
                System.out.print("0-20: ");
                //tampilkan * selama j < underEqual20
                for (int j = 0; j < underEqual20; j++){
                    System.out.print("*");
                }
                //tampilkan pada baris berikutnya
                System.out.println();

                //tampikan "21-40"
                System.out.print("21-40: ");
                //tampilkan * selama i < underEqual40
                for (int i = 0; i < underEqual40; i++) {
                    System.out.print("*");
                }
                //tampilkan pada baris berikutnya
                System.out.println();

                //tampilkan "41-60"
                System.out.print("41-60: ");
                //tampilkan * selama i < underEqual60
                for (int i = 0; i < underEqual60; i++) {
                    System.out.print("*");
                }
                //tampilkan pada baris berikutnya
                System.out.println();

                //tampilkan "61-80"
                System.out.print("61-80: ");
                //tampilkan * selama i < underEqual80
                for (int i = 0; i < underEqual80; i++) {
                    System.out.print("*");
                }
                //tampilkan pada baris berikutnya
                System.out.println();

                //tampilkan "81-100"
                System.out.print("81-100: ");
                //tampilkan * selama i < underEqual00
                for (int i = 0; i < underEqual100; i++) {
                    System.out.print("*");
                }
                
                System.out.println();//memberikan spasi baris selanjutnya untuk menu berikutnya
                System.out.println();//memberikan spasi baris selanjutnya untuk menu berikutnya
                   }
           
       } while(!pilihan.toLowerCase().equals("keluar"));//melakukan perulangan selama !(pilihan = "keluar")
       dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class Soal4
