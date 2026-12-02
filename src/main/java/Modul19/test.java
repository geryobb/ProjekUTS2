/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;

/**
 *
 * @author ASV
 */
public class test {
    public static void main(String[] args) {
        char[] ch = {'b', 'o', 'b', ' '};
        int p = ch[0] - 97;
        int c = (p + 27) % 26;
        char e = (char) (c + 97);
        System.out.println(e);
    }    
}
