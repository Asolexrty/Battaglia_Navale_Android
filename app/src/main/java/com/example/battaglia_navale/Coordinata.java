package com.example.battaglia_navale;


import java.util.Objects;

/**
 * Rappresenta una singola cella della griglia di gioco tramite riga e colonna.
 * E' immutabile: una volta creata una Coordinata non puo' piu' cambiare.
 * Viene usata come "chiave" per identificare celle nelle varie strutture dati
 * (navi, colpi ricevuti, ecc.), percio' ridefinisce equals() e hashCode().
 */
public class Coordinata {

    private final int riga;
    private final int colonna;

    public Coordinata(int riga, int colonna) {
        this.riga = riga;
        this.colonna = colonna;
    }

    public int getRiga() {
        return riga;
    }

    public int getColonna() {
        return colonna;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Coordinata)) return false;
        Coordinata altra = (Coordinata) o;
        return riga == altra.riga && colonna == altra.colonna;
    }

    @Override
    public int hashCode() {
        return Objects.hash(riga, colonna);
    }

    @Override
    public String toString() {
        return "Punto scelto: " + riga + "; " + colonna;
    }
}
