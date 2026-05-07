/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pak.tib.pkg4b;

/**
 *
 * @author ACHMAD SYAIFUL ANAM
 */
public class TUGASPAKTOIB4B{
    public static class methodx {
        public double luas_lingkaran(int diameter) {
            int jari2 = diameter / 2; // Pastikan ini angka 2, bukan 0
            double luas = Math.PI * Math.pow(jari2, 2);
            return luas;
        }
        public static void main(String[] args) {
            //membuat objek dari class methodx
            methodx mt = new methodx();
            
            //memanggil method dan mencetak hasil
            System.out.println("luas_lingkaran: " + mt.luas_lingkaran(20));
            
            System.exit(0);
        }
    }
}
    




    