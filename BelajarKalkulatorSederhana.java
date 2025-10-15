/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package belajar.kalkulator.sederhana;

/**
 *
 * @author User-24
 */
public class BelajarKalkulatorSederhana {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        penjumlahan jumlah = new penjumlahan(5,10,"program penjumlahan");
        pengurangan kurang = new pengurangan(5,10,"program pengurangan");
        perkalian kali = new perkalian(5,10,"program perkalian");
        pembagian bagi = new pembagian(50,3,"program pembagian");
        kuadrat kuadrat = new kuadrat(5,10,"program kuadrat");
        akar akar = new akar(50,"program akar");
    }
    
private static class penjumlahan {
    public penjumlahan(int a, int b, String keterangan) {
        System.out.println(keterangan);
        
        int c;
        c = a+b;
        System.out.println(c);
    }
}

private static class pengurangan {
    public pengurangan(int a, int b, String keterangan) {
        System.out.println(keterangan);
        
        int c;
        c = a-b;
        System.out.println(c);
    }
}

private static class perkalian {
    public perkalian(int a, int b, String keterangan) {
        System.out.println(keterangan);
        
        int c;
        c = a*b;
        System.out.println(c);
    }
}

private static class pembagian {
    public pembagian(int a, int b, String keterangan) {
        System.out.println(keterangan);
        
        int c;
        c = a/b;
        System.out.println(c);
    }
}

private static class kuadrat {
    public kuadrat(int a, int b, String keterangan) {
        System.out.println(keterangan);
        
        int c;
        c = a*a;
        System.out.println(c);
        
        int d;
        d = b*b;
        System.out.println(d);
    }
}

private static class akar {
    public akar(int a, String keterangan) {
        System.out.println(keterangan);
        
        double c = Math.sqrt(a);
        System.out.println(c);
    }
}
}
