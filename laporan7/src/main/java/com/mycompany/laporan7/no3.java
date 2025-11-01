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
public class no3 {
    public static void main(String[] args) {
        Scanner peramal = new Scanner(System.in);
        int tanggal = 0,bulan,tahun;
        String namaBulan = null; 
        System.out.print("Masukan tahun : ");
        tahun = peramal.nextInt();
        System.out.print("Masukan bulan (1-12): ");
        bulan = peramal.nextInt();
        
        switch (bulan){
            case 1: 
                namaBulan = "Januari";
                tanggal = 28;
                break;
            case 2: 
                namaBulan = "February";
                if((tahun%400==0)||((tahun%4==0)&&(tahun%100 !=0))){
                    tanggal = 31;
                }else{
                    tanggal = 28;
                }
                break;
            case 3: 
                namaBulan = "Maret";
                tanggal = 31;
                break;
            case 4: 
                namaBulan = "April";
                tanggal = 30;
                break;
            case 5: 
                namaBulan = "Mei";
                tanggal = 31;
                break;
            case 6: 
                namaBulan = "Juni";
                tanggal = 30;
                break;
            case 7: 
                namaBulan = "Juli";
                tanggal = 31;
                break;
            case 8: 
                namaBulan = "Agustus";
                tanggal = 31;
                break;
            case 9: 
                namaBulan = "September";
                tanggal = 30;
                break;
            case 10: 
                namaBulan = "Oktober";
                tanggal = 31;
                break;
            case 11: 
                namaBulan = "November";
                tanggal = 30;
                break;
            case 12: 
                namaBulan = "Desember";
                tanggal = 31;
                break;
        }
        System.out.println("Jumlah hari dibulan "+namaBulan+" adalah "+tanggal);
    }
}
