package com.example.battaglia_navale;
/*
	Barbaccia Alessandro, Colombo Sebastiano
	Battaglia Navale - versione riorganizzata (OOP)
*/

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Rappresenta una singola nave: la sua dimensione, le celle che occupa
 * sulla griglia e i colpi che ha ricevuto finora.
 * Una nave e' affondata quando tutte le sue celle sono state colpite.
 *
 * Questa e' la classe che nel codice originale non esisteva: le navi
 * erano solo "1" sparsi dentro una matrice di interi, senza nessun
 * oggetto che ne rappresentasse davvero il concetto.
 */
public class Nave {

    private final int dimensione;
    private final Set<Coordinata> celle;
    private final Set<Coordinata> colpiSubiti;

    public Nave(int dimensione, Coordinata partenza, Orientamento orientamento) {
        this.dimensione = dimensione;
        this.celle = new HashSet<>();
        this.colpiSubiti = new HashSet<>();

        for (int i = 0; i < dimensione; i++) {
            int riga = partenza.getRiga() + (orientamento == Orientamento.VERTICALE ? i : 0);
            int colonna = partenza.getColonna() + (orientamento == Orientamento.ORIZZONTALE ? i : 0);
            celle.add(new Coordinata(riga, colonna));
        }
    }

    /** Indica se la nave occupa una determinata cella. */
    public boolean occupa(Coordinata cella) {
        return celle.contains(cella);
    }

    /** Registra un colpo ricevuto su questa nave (se la cella le appartiene). */
    public void colpisci(Coordinata cella) {
        if (occupa(cella)) {
            colpiSubiti.add(cella);
        }
    }

    /** La nave e' affondata quando tutte le sue celle sono state colpite. */
    public boolean isAffondata() {
        return colpiSubiti.size() == celle.size();
    }

    public int getDimensione() {
        return dimensione;
    }

    public Set<Coordinata> getCelle() {
        return Collections.unmodifiableSet(celle);
    }
}
