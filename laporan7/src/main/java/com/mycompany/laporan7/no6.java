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
public class no6 {
    enum Agama {HINDU,BUDHA,YAHUDI,KATOLIK,KRISTEN,ISLAM}
        public static void main(String[] args) {
        String pilihan;
        Scanner penentu = new Scanner(System.in);
        System.out.println("<===Daftar Agama===>");
        System.out.println("Hindu, Budha, Yahudi, Katolik, Kristen, Islam");
        System.out.print("Masukkan nama agama: ");
        pilihan = penentu.nextLine();
        Agama agamaPilihan = null; 
        
        if (pilihan.equalsIgnoreCase("HINDU")) {agamaPilihan = Agama.HINDU;}
        else if (pilihan.equalsIgnoreCase("BUDHA")) {agamaPilihan = Agama.BUDHA;}
        else if (pilihan.equalsIgnoreCase("YAHUDI")) {agamaPilihan = Agama.YAHUDI;}
        else if (pilihan.equalsIgnoreCase("KATOLIK")) {agamaPilihan = Agama.KATOLIK;}
        else if (pilihan.equalsIgnoreCase("KRISTEN")) {agamaPilihan = Agama.KRISTEN;}
        else if (pilihan.equalsIgnoreCase("ISLAM")) {agamaPilihan = Agama.ISLAM;}
        
        if (agamaPilihan != null) {
            String kitabSuci = null;
            String nabi = null;
            switch (agamaPilihan) { 
                case HINDU:
                    kitabSuci = "Veda";
                    nabi = "-";
                    break;
                case BUDHA:
                    kitabSuci = "Tripitaka";
                    nabi = "Sidarta Gautama";
                    break;
                case YAHUDI:
                    kitabSuci = "Taurat";
                    nabi = "Musa";
                    break;
                case KATOLIK:
                case KRISTEN:
                    kitabSuci = "Injil";
                    nabi = "Yesus";
                    break;
                case ISLAM:
                    kitabSuci = "Alquran";
                    nabi = "Muhamad";
                    break;
            }
            System.out.println("Agama      : "+pilihan);
            System.out.println("Kitab Suci : "+kitabSuci);
            System.out.println("Nabi       : "+nabi);

        } else {
            System.out.println("Maaf agama "+pilihan+" tidak ada di daftar");
        }
    }
}
