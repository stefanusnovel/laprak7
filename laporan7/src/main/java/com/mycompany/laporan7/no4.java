/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.laporan7;

/**
 *
 * @author novel
 */
import java.util.Scanner;
public class no4 {
    public static void main(String[] args) {
        Scanner kasir = new Scanner(System.in);
        int banyak,harga = 0,hargaFinal;
        String ukuran;
        
        System.out.print("Masukan ukuran baju (S,M,L,XL,XXL) : ");
        ukuran = kasir.nextLine();
        System.out.print("Masukan banyak baju : ");
        banyak = kasir.nextInt();
        
        switch (ukuran) {
            case "S": harga = 30000;
                break;
            case "M": harga = 38000;
                break;
            case "L": harga = 45000;
                break;
            case "XL": harga = 50000;
                break;
            case "XXL": harga = 60000;
                break;
        }
        hargaFinal = banyak*harga;
        System.out.println("Harga baju dengan ukuran "+ukuran+" adalah "+hargaFinal);
    }
}
