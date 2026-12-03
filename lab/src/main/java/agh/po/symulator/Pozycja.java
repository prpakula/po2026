package agh.po.symulator;

public class Pozycja {
    protected double x;
    protected double y;

    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }


    public double getX(){
        return x;
    }

    public double getY(){
        return y;
    }



    public void przemiesc(double dt,double v, Pozycja cel){
        if(cel == null || dt<= 0 || v<= 0){
            return;
        }

        double dx = cel.getX() - this.getX();
        double dy = cel.getY() - this.getY();
        double odleglosc = Math.sqrt(dx*dx + dy*dy);
        double krok = v * dt;

        if (odleglosc<= krok){
            this.x = cel.getX();
            this.y = cel.getY();
        } else {
            this.x += krok * (dx / odleglosc);
            this.y += krok * (dy / odleglosc);
        }
    }


    public String getPozycja() {
        return "(" + x + ", " + y + ")";
    }
}

