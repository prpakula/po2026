package agh.po.symulator;

public class Samochód {
    protected boolean stanWlaczenia;
    protected String nrRejest;
    protected String model;

    private Silnik silnik;
    private SkrzyniaBiegów skrzynia;
    private Pozycja aktualnaPozycja;

    public Samochód(String nrRejest, String model, Silnik silnik, SkrzyniaBiegów skrzynia, Pozycja aktualnaPozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;
    }

    public void wlacz(){
        this.stanWlaczenia = true;
        this.silnik.uruchom();
    }

    this void wylacz(){
        this.stanWlaczenia = false;
        this.silnik.zatrzymaj();
        this.skrzynia.zerujBieg();
    }

    public void wyswietlStan() {
        System.out.println("=== STAN SAMOCHODU (" + model + ") ===");
        System.out.println("Włączony: " + stanWlaczenia);
        System.out.println("Obroty silnika: " + silnik.getObroty());
        System.out.println("Aktualny bieg: " + skrzynia.getAktBieg());
        System.out.println("Sprzęgło wciśnięte: " + skrzynia.getSprzeglo().getStanSprzegla());
        System.out.println("Pozycja: " + aktualnaPozycja.getPozycja());
    }


}
