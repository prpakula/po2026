package agh.po.symulator;

import java.util.ArrayList;
import java.util.List;

public class Samochód {
    protected boolean stanWlaczenia;
    protected String nrRejest;
    protected String model;

    private Silnik silnik;
    private SkrzyniaBiegów skrzynia;
    private Pozycja aktualnaPozycja;

    private final List<SamochodListener> listeners = new ArrayList<>();

    public Samochód(String nrRejest, String model, Silnik silnik, SkrzyniaBiegów skrzynia, Pozycja aktualnaPozycja) {
        this.nrRejest = nrRejest;
        this.model = model;
        this.silnik = silnik;
        this.skrzynia = skrzynia;
        this.aktualnaPozycja = aktualnaPozycja;
        this.stanWlaczenia = false;
    }

    public void addListener(SamochodListener l) {
        listeners.add(l);
    }

    public void removeListener(SamochodListener l) {
        listeners.remove(l);
    }

    private void notifyListeners() {
        for (SamochodListener l : listeners) {
            l.update();
        }
    }

    public void wlacz() {
        this.stanWlaczenia = true;
        this.silnik.uruchom();
        notifyListeners();
    }

    public void wylacz() {
        this.stanWlaczenia = false;
        this.silnik.zatrzymaj();
        this.skrzynia.zerujBieg();
        notifyListeners();
    }

    public void zwiekszBieg() {
        this.skrzynia.zwiekszBieg();
        notifyListeners();
    }

    public void zmniejszBieg() {
        this.skrzynia.zmniejszBieg();
        notifyListeners();
    }

    public void dodajGazu() {
        this.silnik.zwiekszObroty();
        notifyListeners();
    }

    public void ujmijGazu() {
        this.silnik.zmniejszObroty();
        notifyListeners();
    }

    public void wcisnijSprzeglo() {
        this.skrzynia.getSprzeglo().wcisnij();
        notifyListeners();
    }

    public void zwolnijSprzeglo() {
        this.skrzynia.getSprzeglo().zwolnij();
        notifyListeners();
    }

    public double getAktPredkosc() {
        if (!stanWlaczenia || skrzynia.getSprzeglo().getStanSprzegla()) {
            return 0.0;
        }
        double A = 0.02;
        return A * silnik.getObroty() * skrzynia.getAktPrzelozenie();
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
}