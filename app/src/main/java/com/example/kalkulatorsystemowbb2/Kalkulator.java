package com.example.kalkulatorsystemowbb2;

public class Kalkulator {
    public static int przeliczNaSystemDziesietny(String liczbaTekstowo, int system){
        int wynik = 0;
        int potega = 1;
        for(int i = liczbaTekstowo.length()-1; i>=0; i--){
            if((int)liczbaTekstowo.charAt(i)>=(int)'A' && (int)liczbaTekstowo.charAt(i)<=(int)'F'){
                wynik = wynik+ potega * ((int)liczbaTekstowo.charAt(i)-(int)'A'+10);
            }else{
                wynik = wynik+ potega * Integer.parseInt(liczbaTekstowo.charAt(i) + "");
            }
            potega*=system;
        }
        return wynik;
    }
    public static String przeliczZSystemuDzisietnego(int liczba, int system){
        String wynik = "";
        while(liczba>0){
            int cyfra = liczba% system;
            if(cyfra>9){
                wynik = (char)(cyfra+55) + wynik;
            }else{
                wynik = cyfra + wynik;
            }

            liczba = liczba / system;
        }
        return wynik;
    }
}
