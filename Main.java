/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

/**
 *
 * @author NADYA
 */
class Hitung {
    int tambah(int a, int b) {
        return a + b;
    }
    int tambah(int a, int b, int c) {
        return a + b + c;
    }
    double tambah(double a, double b) {
        return a + b;
    }
}
public class Main {
    public static void main(String[] args) {
        Hitung h = new Hitung();
        System.out.println("2 angka: " + h.tambah(5, 3));
        System.out.println("3 angka: " + h.tambah(5, 3, 2));
        System.out.println("Double: " + h.tambah(2.5, 3.5));
    }
}