package com.example.inf04kosci;

import java.util.ArrayList;
import java.util.Random;

public class Kosc {
    public static int liczbaInstancjiKosci;
    public ArrayList<String> nazwyPlikow;
    public int liczbaOczek;
    public int idZdjecia;
    public boolean czyDostepna;

    public Kosc(int liczbaOczek){
        if(liczbaOczek > 6 || liczbaOczek < 1){
            this.liczbaOczek = 0;
            this.idZdjecia = 0;
        }
        else {
            this.liczbaOczek = liczbaOczek;
            this.idZdjecia = liczbaOczek;
        }
        this.czyDostepna = true;
        liczbaInstancjiKosci++;

        nazwyPlikow = new ArrayList<>();
        this.nazwyPlikow.add("kosc0.png");
        this.nazwyPlikow.add("kosc1.png");
        this.nazwyPlikow.add("kosc2.png");
        this.nazwyPlikow.add("kosc3.png");
        this.nazwyPlikow.add("kosc4.png");
        this.nazwyPlikow.add("kosc5.png");
        this.nazwyPlikow.add("kosc6.png");

    }
    public Kosc(){
        Random random = new Random();
        int liczbaLosowa = random.nextInt(6)+1;
        this.liczbaOczek = liczbaLosowa;
        this.idZdjecia = liczbaLosowa;
        this.czyDostepna = true;
        liczbaInstancjiKosci++;

        nazwyPlikow = new ArrayList<>();
        this.nazwyPlikow.add("kosc0.png");
        this.nazwyPlikow.add("kosc1.png");
        this.nazwyPlikow.add("kosc2.png");
        this.nazwyPlikow.add("kosc3.png");
        this.nazwyPlikow.add("kosc4.png");
        this.nazwyPlikow.add("kosc5.png");
        this.nazwyPlikow.add("kosc6.png");
    }

    public void rzutKosci(){

        if(this.czyDostepna == true){
            Random random = new Random();
            int liczbaLosowa = random.nextInt(6)+1;
            this.liczbaOczek = liczbaLosowa;
            this.idZdjecia = liczbaLosowa;
        }
    }
    public void blokuj(){
        this.czyDostepna = false;
    }

    public String wartoscKosci(){
        String iloscOczek = "";

        if(this.liczbaOczek == 1){
            iloscOczek = "jeden";
        }
        if(this.liczbaOczek == 2){
            iloscOczek = "dwa";
        }
        if(this.liczbaOczek == 3){
            iloscOczek = "trzy";
        }
        if(this.liczbaOczek == 4){
            iloscOczek = "cztery";
        }
        if(this.liczbaOczek == 5){
            iloscOczek = "piec";
        }
        if(this.liczbaOczek == 6){
            iloscOczek = "szesc";
        }
        return iloscOczek;
    }

    public static int getLiczbaInstancjiKosci() {
        return liczbaInstancjiKosci;
    }

    public static void setLiczbaInstancjiKosci(int liczbaInstancjiKosci) {
        Kosc.liczbaInstancjiKosci = liczbaInstancjiKosci;
    }

    public ArrayList<String> getNazwyPlikow() {
        return nazwyPlikow;
    }

    public void setNazwyPlikow(ArrayList<String> nazwyPlikow) {
        this.nazwyPlikow = nazwyPlikow;
    }

    public int getLiczbaOczek() {
        return liczbaOczek;
    }

    public void setLiczbaOczek(int liczbaOczek) {
        this.liczbaOczek = liczbaOczek;
    }

    public int getIdZdjecia() {
        return idZdjecia;
    }

    public void setIdZdjecia(int idZdjecia) {
        this.idZdjecia = idZdjecia;
    }

    public boolean isCzyDostepna() {
        return czyDostepna;
    }

    public void setCzyDostepna(boolean czyDostepna) {
        this.czyDostepna = czyDostepna;
    }
}
