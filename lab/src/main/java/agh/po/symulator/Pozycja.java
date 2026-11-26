package agh.po.symulator;

public class Pozycja {
    double x;
    double y;
    public Pozycja(double x, double y){
        this.x = x;
        this.y = y;
    }
    void UpdatePosition(double X, double Y){
        x = X;
        y = Y;
    }
    String getPosition(){
        return "Pozycja samochodu to : " + x + "  " + y;
    }
    double getX(){
        return x;
    }
    double getY(){
        return y;
    }

    void przemiesc(double dt, double V, Pozycja cel){
        double dx = cel.x - this.x;
        double dy = cel.y - this.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);
        if (odleglosc == 0) {
            return;
        }
        double kierunekX = dx / odleglosc;
        double kierunekY = dy / odleglosc;
        double krok = V * dt;


            if (krok >= odleglosc) {
                this.x = cel.x;
                this.y = cel.y;
            } else {

                this.x += kierunekX * krok;
                this.y += kierunekY * krok;
                odleglosc -= krok;
            }

    }
    }


