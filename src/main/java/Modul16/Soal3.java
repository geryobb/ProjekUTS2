/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
//Soal 3
//mulai
//    for (int i = 1; i <= 12; i++)
//        for (int j = 1; j <= 60; j++)
//            tampilkan "Detik: "
//            for (int k = 1; k <= 60; k++)
//                tampilkan k + " "
//            }
//            barisBaru()
//            barisBaru()
//
//            tampilkan "Menit: " + j
//            barisBaru()
//        }
//        tampilkan "Jam: " + i
//        tampilkan "============================================================"
//    }
//akhir
public class Soal3 {//awal class Soal3
    public static void main(String[] args) {//awal program yang dijalankan
        for(int i = 1; i <= 12; i++){//melakukan peruangan selama i<=12 (loop untuk jam)
            for(int j = 1; j <= 60; j++){//melakukan perulangan selama j<=60 (loop untuk menit)
                System.out.print("Detik: ");//menampilkan "Detik: "
                for(int k = 1; k <= 60; k++){//melakukan perulangan selama <=60 (loop untuk  detik)
                    System.out.print(k+" ");//menampilkan k (mulai dari 1-60)
                }//alhir loop detik
                
                //menampilkan ke baris selanjutnya
                System.out.println();
                System.out.println();
                
                //menampilkan "Menit: "
                System.out.println("Menit: "+j);
                System.out.println();
                
            }//akhir loop menit
            
            System.out.println("Jam: "+i);//menampilkan "Jam: "
            System.out.println("================================================");//memisahkan antara antara sequence detik, menit, jam
        }//akhir loop jam
    }//akhir program yang dijalankan
}//akhir class Soal3
