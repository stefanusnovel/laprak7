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
public class no5 {
    public static void main(String[] args) {
        Scanner bosBesar = new Scanner(System.in);
        double bonus = 0,bonusTahun;
        int masaKerja, golongan, gaji;
        System.out.print("Masukan masa kerja : ");
        masaKerja = bosBesar.nextInt();
        System.out.print("Masukan golongan anda : ");
        golongan = bosBesar.nextInt();
        System.out.print("Masukan gaji anda : ");
        gaji = bosBesar.nextInt();
        
        switch (golongan){
            case 1: 
            if(masaKerja >=0 && masaKerja <=10)bonus = 0.50;
            else if(masaKerja >= 11 && masaKerja <= 20)bonus = 0.60;
            else if(masaKerja >= 21 && masaKerja <=30)bonus = 0.70;
            break;
            case 2:
            if(masaKerja >=0 && masaKerja <=10)bonus = 0.60;
            else if(masaKerja >= 11 && masaKerja <= 20)bonus = 0.70;
            else if(masaKerja >= 21 && masaKerja <=30)bonus = 0.80;
            break;
            case 3:
            if(masaKerja >=0 && masaKerja <=10)bonus = 0.70;
            else if(masaKerja >= 11 && masaKerja <= 20)bonus = 0.80;
            else if(masaKerja >= 21 && masaKerja <=30)bonus = 0.90;
            break;
            case 4: 
            if(masaKerja >=0 && masaKerja <=10)bonus = 0.80;
            else if(masaKerja >= 11 && masaKerja <= 20)bonus = 0.90;
            else if(masaKerja >= 21 && masaKerja <=30)bonus = 1.00;
            break;
        }
        bonusTahun = gaji*bonus;
        System.out.println("Bonus anda dengan gaji "+gaji+" adalah "+bonusTahun);
    }
}
