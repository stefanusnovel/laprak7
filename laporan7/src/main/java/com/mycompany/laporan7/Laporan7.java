/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.laporan7;

/**
 *
 * @author novel
 */
public class Laporan7 {
    
    public static void main(String[] args) {
        int month=8;
        String monthString;
        switch (month){
            case 1 : monthString ="January";
                    break;
            case 2 : monthString ="Febuary";
                    break;
            case 3 : monthString ="March";
                    break;
            case 4 : monthString ="April";
                    break;
            case 5 : monthString ="May";
                    break;
            case 6 : monthString ="June";
                    break;
            case 7 : monthString ="July";
                    break;
            case 8 : monthString ="August";
                    break;
            case 9 : monthString ="September";
                    break;
            case 10 : monthString ="Oktober";
                    break;
            case 11 : monthString ="November";
                    break;
            case 12 : monthString ="Desember";
                    break;
            default : monthString ="Invalid month";
                    break;
        }
        System.out.println(monthString);
    }
}
