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

    public void wylacz(){
        this.stanWlaczenia = false;
        this.silnik.zatrzymaj();
        this.skrzynia.zerujBieg();
    }

    public void jedzDo(Pozycja cel) {
        double v = getAktPredkosc();
        if (v <= 0 || cel == null) {
            return;
        }
        double dt = 0.1;
        while (aktualnaPozycja.getX() != cel.getX() || aktualnaPozycja.getY() != cel.getY()) {
            aktualnaPozycja.przemiesc(dt, v, cel);
        }
    }

    public double getAktPredkosc(){
        if(!stanWlaczenia || skrzynia.getSprzeglo().getStanSprzegla()){
            return 0.0;
        }
        double A = 0.02;
        return A * silnik.getObroty() * skrzynia.getAktPrzelozenie();

    }



    public void wyswietlStan() {
        System.out.println("=== STAN SAMOCHODU (" + model + ") ===");
        System.out.println("Włączony: " + stanWlaczenia);
        System.out.println("Obroty silnika: " + silnik.getObroty());
        System.out.println("Aktualny bieg: " + skrzynia.getAktBieg());
        System.out.println("Sprzęgło wciśnięte: " + skrzynia.getSprzeglo().getStanSprzegla());
        System.out.println("Pozycja: " + aktualnaPozycja.getPozycja());
    }

    public String getNrRejest() {
        return nrRejest;
    }

    public String getModel() {
        return model;
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegów getSkrzynia() {
        return skrzynia;
    }

    public Pozycja getAktualnaPozycja() {
        return aktualnaPozycja;
    }

    public double getWaga() {
        return silnik.getWaga() + skrzynia.getWaga() + skrzynia.getSprzeglo().getWaga();
    }

    @Override
    public String toString() {
        return model + " (" + nrRejest + ")";
    }
    public static void main(String[] args) {
        Sprzęgło sprzeglo = new Sprzęgło("Zwykłe", 5.5, 450.0);
        SkrzyniaBiegów skrzynia = new SkrzyniaBiegów("Manualna 5", 45.0, 2500.0, 6, sprzeglo);
        Silnik silnik = new Silnik("1.6 Benzyna", 120.0, 5000.0, 6500);
        Pozycja pozycja = new Pozycja(0, 0);

        Samochód auto = new Samochód("Rz 9379G", "Focus", silnik, skrzynia, pozycja);

        auto.wlacz();

        sprzeglo.wcisnij();
        skrzynia.zwiekszBieg();   // bieg 1
        skrzynia.zwiekszBieg();   // bieg 2
        skrzynia.zmniejszBieg();  // powrót na bieg 1
        sprzeglo.zwolnij();

        auto.wyswietlStan();


        auto.wyswietlStan();

        auto.jedzDo((new Pozycja(500,500)));
        System.out.println((auto.aktualnaPozycja.getPozycja()));

        System.out.println(silnik.getObroty());
        auto.wylacz();
        System.out.println(silnik.getObroty());
    }
}
