/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

public class Main2 {

    static class Hewan {
        void suara() {
            System.out.println("Hewan mengeluarkan suara");
        }
    }
    static class Kucing extends Hewan {
        @Override
        void suara() {
            System.out.println("Kucing mengeong");
        }
    }
    static class Anjing extends Hewan {
        @Override
        void suara() {
            System.out.println("Anjing menggonggong");
        }
    }
    public static void main(String[] args) {
        Hewan h1 = new Kucing();
        Hewan h2 = new Anjing();
        h1.suara();
        h2.suara();
    }
}
