package Modul18;
import java.util.Scanner;//mengimpor objek scanner
public class Soal6 {//awal class Soal6
    public static void main(String[] args) {//awal program yang dijalankan
        //deklarasi scanner dan inisialisasi variabel n
        Scanner dante = new Scanner(System.in);
        int n = 0;
        
        do{//melakukan code berikut:
        //meminta input variabel n
        System.out.print("Masukkan jumlah mahasiswa: ");
        n = dante.nextInt();
        if (n < 10){//apakah n < 10
            System.out.println("jumlah data harus minimal 10!");//menampilkan peringatan
        }
        } while (n < 10);//melakukan perulangan selama n < 10

        dante.nextLine();//menerima \n dari input n
        
        //mendeklarasikan aray berikut dengan elemen sebanyak n
        String[] nim = new String[n];
        String[] nama = new String[n];
        double[] us1 = new double[n];
        double[] us2 = new double[n];
        double[] uas = new double[n];
        double[] totalNilai = new double[n];
        char[] nilaiAkhir = new char[n];
        
        int i = 0;//mendeklarasikan dan inisialisasi i = 0
        
        do{//melakukan code berikut:
            nim[i] = bacaString(dante, "Masukkan NIM: ");//memanggil metode bacaString dan memberikan parameter scanner dante dan kata permintaan
            nama[i] = bacaString(dante, "Masukkan nama: ");//memanggil metode bacaString dan memberikan parameter scanner dante dan kata permintaan
            us1[i] = bacaInput(dante, "Masukkan nilai us1: ");//memanggil metode bacaInput dan memberikan parameter scanner dante dan kata permintaan
            us2[i] = bacaInput(dante, "Masukkan nilai us2: ");//memanggil metode bacaInput dan memberikan parameter scanner dante dan kata permintaan
            uas[i] = bacaInput(dante, "Masukkan nilai uas: ");//memanggil metode bacaInput dan memberikan parameter scanner dante dan kata permintaan
            totalNilai[i] = hitungNilai(us1[i], us2[i], uas[i]);//memanggil metode hitungNilai dan memberikan parameter us1, us2, uas
            nilaiAkhir[i] = nilaiAkhir(totalNilai[i]);//memanggil metode nilaiAkhir dan memberikan parameter totalNilai
            
            if (us1[i] < 0 || us2[i] < 0 || uas[i] < 0){//apakah ada nilai yang negatif
                System.out.println("Invalid input, silahkan ulangi!");//jika benar, tampilkan peringatan
            } else {//jika salah:
                i++;//i + 1
            }
            dante.nextLine();//menerima \n dari input sebelumnya
            System.out.println("");//memberikan baris baru
            
        } while(i < n);//melakukan perulangan selama i < n
        
        //menampilkan dafter nilai 
        System.out.println("Dafter Nilai Mahasiswa TI USD");
        System.out.println("No.   "+"NIM      "+"Nama         "+"US1      "+"US2      "+"UAS      "+"TOTAL        "+"FINAL");
        System.out.println("=============================================================================================");
        for (int j = 0; j < n; j++) {//melakukan peulangan sebanyak n kali
            System.out.println((j+1)+"  "+nim[j]+"  "+nama[j]+"     "+us1[j]+"      "+us2[j]+"      "+uas[j]+"      "+totalNilai[j]+"        "+nilaiAkhir[j]);//menampilkan data
        }
        
        bubbleSort(nim, nama, us1, us2, uas, totalNilai, nilaiAkhir, n);//memanggil metode bubbleSort dan memberikan parameter tersebut
        System.out.println("");//memberikan baris baru
        
        //menampilkan dafter nilai yang telah diurutkan
         System.out.println("Dafter Nilai Mahasiswa TI USD Urut Terbaik");
        System.out.println("No.   "+"NIM      "+"Nama         "+"US1      "+"US2      "+"UAS      "+"TOTAL        "+"FINAL");
        System.out.println("=============================================================================================");
        for (int j = 0; j < n; j++) {//melakukan perulangan sebanyak n kali
            System.out.println((j+1)+"  "+nim[j]+"  "+nama[j]+"     "+us1[j]+"      "+us2[j]+"      "+uas[j]+"      "+totalNilai[j]+"        "+nilaiAkhir[j]);//menampilkan data
        }
        
    }//akhir program yang dijalankan
    
    static double bacaInput(Scanner dante, String word){//deklarasi metode yang mengembalikan nilai double dan menerima parameter scanner dan string
        //meminta input dari pengguna
        System.out.print(word);
        double n = dante.nextDouble();
        return n;//mengembalikan nilai n
    }
    static String bacaString(Scanner dante, String word){//deklarasi metode yang mengembalikan string dan menerima parameter scanner dan string
        //meminta input dari pengguna
        System.out.print(word);
        String s = dante.nextLine();
        return s;//mengembalikan string
    }
    static double hitungNilai(double us1, double us2, double uas){//deklarasi metode yang mengembalikan double dan menerima parameter us1, us2, uas
        double total = (us1*0.3) + (us2*0.3) + (uas*0.4);//menghitung nilai total 
        return total;//mengembalikan total
    }
    static void bubbleSort (String[] nim, String[] nama, double[] us1, double[] us2, double[] uas, double[] totalNilai, char[] nilaiAkhir, int n){//deklarasi metode yang tidak mengembalikan nilai dan menerima parameter tersebut
        for (int i = 0; i < n-1; i++) {//melakukan perulangan sebanyak n-1 kali
            for (int j = 0; j < n-1; j++) {//melakukan perulangan sebanyak n-1 kali
                if (totalNilai[j] < totalNilai[j+1]){//apakah elemen totalNilai ke-j < elemen totalNilai ke-j+1
                    //jika benar:
                    swapString(nim, j, j+1);//memanggil metode swapString dan memberikan parameter nim, j, j+1
                    swapString(nama, j, j+1);//memanggil metode swapString dan memberikan parameter nama, j, j+1
                    swapDouble(us1, j, j+1);//memanggil metode swapDouble dan memberikan parameter us1, j, j+1
                    swapDouble(us2, j, j+1);//memanggil metode swapDouble dan memberikan parameter us2, j, j+1
                    swapDouble(uas, j, j+1);//memanggil metode swapDouble dan memberikan parameter uas, j, j+1
                    swapDouble(totalNilai, j, j+1);//memanggil metode swapDouble dan memberikan parameter totalNilai, j, j+1
                    swapChar(nilaiAkhir, j, j+1);//memanggil metode swapChar dan memberikan parameter nilaiAkhir, j, j+1
                }
            }
        }
    }
    static void swapDouble (double[] nilai, int a, int b){//deklarasi metode yang tidak mengembalikan nilai dan menerima parameter array nilai, a, b
        double temp;//deklarasi variabel temp
        temp = nilai[a];//menyimpan nilai elemen ke-a array nilai ke temp
        nilai[a] = nilai[b];//menyimpan nilai elemen ke-b array nilai ke elemen ke-a array nilai
        nilai[b] = temp;//menyimpan nilai variabel temp ke elemen ke-b array nilai
    }
    static void swapString (String[] string, int a, int b){//deklarasi metode yang tidak mengembalikan nilai dan menerima parameter array string, a, b
        String temp;//deklarasi variabel temp
        temp = string[a];//menyimpan string elemen ke-a array string ke temp
        string[a] = string[b];//menyimpan string elemen ke-b array nilai ke elemen ke-a array nilai
        string[b] = temp;//menyimpan string variabel temp ke elemen ke-b array string
    }
    static void swapChar (char[] huruf, int a, int b){//deklarasi metode yang tidak mengembalikan nilai dan menerima parameter array huruf, a, b
        char temp;//deklarasi variabel temp
        temp = huruf[a];//menyimpan char elemen ke-a array huruf ke temp
        huruf[a] = huruf[b];//menyimpan char elemen ke-b array huruf ke elemen ke-a array huruf
        huruf[b] = temp;//menyimpan char variabel temp ke elemen ke-b array huruf
    }
    static char nilaiAkhir (double totalNilai){//deklarasi metode yang mengembalikan char dan menerima parameter totalNilai
        if (totalNilai >= 80 ){//apakah totalNilai >= 80
                return 'A';//jika benar, mengembalikan char 'A'
            } else if (totalNilai >= 65){//jika salah, apakah totalNilai >= 65
                return 'B';//jika benar, mengembalikan char 'B'
            } else if (totalNilai >= 55){//jika salah, apakah totalNilai >= 55
                return 'C';//jika benar, mengembalikan char 'C'
            } else if (totalNilai >= 45){//jika salah, apakah totalNilai >= 45
                return 'D';//jika benar, mengembalikan 'D'
            } else {
                return 'E';//jika salah, mengembalikan 'E'
            }
    }
}//akhir class Soal6
