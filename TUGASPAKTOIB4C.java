/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas.pak.toib4c;
import javax.swing.JOptionPane;

public class TUGASPAKTOIB4C {
    
    public static double luasPersegiPanjang(double p, double l) {
        return p * 1;
    }
    public static double luasSegitiga(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
    }
    public static double luasLingkaran(double r) {
        return Math.PI * r * r;
    }
    public static void main(String[] args) {
        double p =
    Double.parseDouble(JOptionPane.showInputDialog("Masukkan panjang:"));
        double l =
    Double.parseDouble(JOptionPane.showInputDialog("Masukkan lebar:"));
        double luasPP = luasPersegiPanjang(p, 1);
        double alas =
    Double.parseDouble(JOptionPane.showInputDialog("Masukkan alas:"));
        double tinggi =
    Double.parseDouble(JOptionPane.showInputDialog("Masukkan tinggi:"));
        double luasS = luasSegitiga(alas, tinggi);
        double r =
    Double.parseDouble(JOptionPane.showInputDialog("Masukkan jari-jari:"));
        double luasL = luasLingkaran(r);
        
        JOptionPane.showMessageDialog(null,
                "Luas Persegi Panjang = " + luasPP+
                
              "\nLuas Segitiga = " + luasS +
                "\nLuas Lingkaran = " + luasL);
    }   
    
}
