package agh.po.symulator;

public class SkrzyniaBiegów extends Komponent {
    protected int aktualnyBieg;
    protected int iloscBiegow;
    protected double aktualnePrzelozenie;
    protected Sprzęgło sprzeglo;

    public SkrzyniaBiegów(String nazwa, double waga, double cena, int iloscBiegow, Sprzęgło sprzeglo) {
        super(nazwa, waga, cena);
        this.iloscBiegow = iloscBiegow;
        this.sprzeglo = sprzeglo;
        this.aktualnyBieg = 0; // luz
        this.aktualnePrzelozenie = 0.0;
    }

    public void zwiekszBieg() {
        if (!sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg < iloscBiegow) {
            aktualnyBieg++;
            aktualnePrzelozenie = aktualnyBieg * 0.5;
        }
    }

    public void zmniejszBieg() {
        if (!sprzeglo.getStanSprzegla()) {
            throw new IllegalStateException("Nie można zmienić biegu bez wciśniętego sprzęgła!");
        }
        if (aktualnyBieg > 0) {
            aktualnyBieg--;
            aktualnePrzelozenie = aktualnyBieg * 0.5;
        }
    }

    public void zerujBieg() {
        this.aktualnyBieg = 0;
        this.aktualnePrzelozenie = 0.0;
    }

    public int getAktBieg() {
        return aktualnyBieg;
    }

    public double getAktPrzelozenie() {
        return aktualnePrzelozenie;
    }

    public Sprzęgło getSprzeglo() {
        return sprzeglo;
    }
}