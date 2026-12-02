package ifbelajar;
import java.util.Scanner;
public class ArrayIF {
    public static void main(String[] args) {
    /*int[] nilai = {95, 90, 85, 86, 65, 31, 100, 42, 66, 200, 42, 666};
    int max = nilai[0];
        for (int i = 0; i < nilai.length; i++) {
            if(max<nilai[i]){
                max = nilai[i];
            }
        }
        System.out.println(max);*/

        Scanner dante = new Scanner(System.in);
        int[] nilai = new int[5];
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nama orang ke-"+(i+1) + " : " );
            nilai[i] = dante.nextInt();
        }
        for (int a : nilai){
            System.out.println("Haloooooooooo "+a);
        }
    }
}
