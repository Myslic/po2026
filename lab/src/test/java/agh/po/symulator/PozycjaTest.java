package agh.po.symulator;

import org.junit.Assert;
import org.junit.Test;

import static org.junit.Assert.*;

public class PozycjaTest {
    Pozycja aktualna = new Pozycja(0,0);
    Pozycja cel = new Pozycja(10,10);
    @Test
    public void przemiesc() {
        aktualna.przemiesc(1.0,3.0, cel);
        Assert.assertEquals(2.1, aktualna.getX(),0.5 );
        Assert.assertEquals(2.1, aktualna.getY(),0.5);

        aktualna.przemiesc(1.0,3.0, cel);
        Assert.assertEquals(4.2, aktualna.getX(),0.5 );
        Assert.assertEquals(4.2, aktualna.getY(),0.5);

        aktualna.przemiesc(1.0,3.0, cel);
        Assert.assertEquals(6.3, aktualna.getX(),0.5 );
        Assert.assertEquals(6.3, aktualna.getY(),0.5);

        aktualna.przemiesc(1.0,3.0, cel);
        Assert.assertEquals(8.4, aktualna.getX(),0.5 );
        Assert.assertEquals(8.4, aktualna.getY(),0.5);

        aktualna.przemiesc(1.0,3.0, cel);
        Assert.assertEquals(10.0, aktualna.getX(),0.5 );
        Assert.assertEquals(10.0, aktualna.getY(),0.5);

    }
}