package com.example.battaglia_navale;

import java.util.Random;

/**
 * Incapsula la logica con cui la CPU sceglie dove sparare: sceglie una
 * cella casuale tra quelle della griglia bersaglio non ancora colpite.
 * Separare questa logica in una classe propria (invece di tenerla dentro
 * Partita) rende piu' semplice, in futuro, sostituirla con una strategia
 * diversa senza toccare il resto del gioco.
 */
public class CPU {

    private final Random random;

    public CPU() {
        this.random = new Random();
    }

    public Coordinata scegliColpo(Griglia bersaglio) {
        Coordinata cella;
        do {
            cella = new Coordinata(random.nextInt(Griglia.RIGHE), random.nextInt(Griglia.COLONNE));
        } while (bersaglio.isColpita(cella));
        return cella;
    }
}
