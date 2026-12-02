/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
import java.util.Scanner;//mengimpor objek scanner
//Soal 4
//Mulai
//	deklarasi a, b, c, D, x1, x2, y
//	meminta a 
//	meminta b 
//	meminta c
//	D = b*b-(4*a*c)
//	if(D>0)
//		x1 = (-b+Math.sqrt(D))/(2*a);
//		x2 = (-b-Math.sqrt(D))/(2*a);
//		tampilkan y = ax^d2 + bx + c
//		tampilkan akar-akarnya
//              if (x1<x2)
//                  for(x1;x1<=x2;x1+0.25)
//                          y = ax2 + bx + c
//                          tampilkan x1
//                          tampilkan y
//              else
//                  for(x2;x2<=x1;x2+0.25)
//                      y = ax2 + bx + c
//                          tampilkan x2
//                          tampilkan y
//      else 
//          tampilkan persamaan kuadrat tidak memiliki 2 akar
//akhir
public class NilaiY {//awal class NilaiY
    public static void main(String[] args) {//awal program yang akan dijalankan
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel berikut sebagai double
        double a, b, c, D, x1, x2, y;
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel a
        System.out.print("Masukkan nilai a: ");
        a = dante.nextDouble();
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel b
        System.out.print("Masukkan nilai b: ");
        b = dante.nextDouble();
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel c
        System.out.print("Masukkan nilai c: ");
        c = dante.nextDouble();
        
        D = b*b-(4*a*c);//menghitung D (diskriminan)
        System.out.println("D = "+D);//tampilkan nilai D
        
        if (D>0){//apakah nilai D>0
            
            //jika benar hitunglah nilai x1 dan x2
            x1 = (-b+Math.sqrt(D))/(2*a);
            x2 = (-b-Math.sqrt(D))/(2*a);
            
            //menampilkan persamaan kuadrat, akar-akarnya, dan rentang nilai x
            System.out.println("y = "+a+"x2 + "+b+"x + "+c);
            System.out.println("Akar-akarnya: "+x1+" dan "+x2);
            System.out.println("Nilai y untuk beberapa nilai x diantara "+x1+" dan "+x2+" adalah: ");
            System.out.print("x       ");
            System.out.println("y = "+a+"x2 + "+b+"x + "+c);
            
            if(x1<x2){//apakah nilai x1<x2
                //jika benar lakukan pernyataan berikut ini:
                for(double i = x1;i<=x2;i+=0.25){//lakukan perulangan selama nilai i<=x2
                    System.out.print(i+"        ");//tampilkan nilai i
                    y = (a*i*i)+(b*i)+c;//hitungah nilai y
                    System.out.println(y);//tanpilkan nilai y
                }//akhir perulangan
            } else {//jika salah, lakukan pernyataan berikut ini:
                for(double i = x2;i<=x1;i+=0.25){//lakukan perulangan selama nilai i<=x1
                    System.out.print(i+"        ");//tampilkan nilai i
                    y = (a*i*i)+(b*i)+c;//hitunglah nilai y
                    System.out.println(y);//tampilkan nilai y
                }//akhir perulangan
            }
            
        } else{//jika salah, tampilkan "Persamaan kuadrat tidak memiliki 2 akar!"
            System.out.println("Persamaan kuadrat tidak memiliki 2 akar!");
        }
        dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class NilaiY
