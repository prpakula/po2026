package agh.po.symulator;

public class Pozycja {
    protected double x;
    protected double y;

    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }
    public void aktualizujPozycje(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }
}
