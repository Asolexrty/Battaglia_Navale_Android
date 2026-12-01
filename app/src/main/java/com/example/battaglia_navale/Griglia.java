package com.example.battaglia_navale;

import java.util.*;

/**
 * Rappresenta il campo di battaglia (10x10) di un giocatore: le navi
 * presenti e i colpi ricevuti. Si occupa sia del posizionamento delle
 * navi (manuale o casuale) sia della gestione dei colpi e della
 * condizione di vittoria, cosi' che le classi grafiche non debbano piu'
 * manipolare direttamente matrici di interi.
 */
public class Griglia{

    public static final int RIGHE = 10;
    public static final int COLONNE = 10;
    public static final int[] DIMENSIONE_NAVI = {5, 4, 3, 3, 2};

    private final List<Nave> navi;
    private final Set<Coordinata> colpiRicevuti;

    public Griglia() {
        this.navi = new ArrayList<>();
        this.colpiRicevuti = new HashSet<>();
    }

    /** Somma delle dimensioni di tutte le navi previste (usata anche per sapere quante celle servono a vincere). */
    public static int celleTotaliNavi() {
        int totale = 0;
        for (int dimensione : DIMENSIONE_NAVI) {
            totale += dimensione;
        }
        return totale;
    }

    public boolean dentroLimiti(Coordinata cella) {
        return cella.getRiga() >= 0 && cella.getRiga() < RIGHE
                && cella.getColonna() >= 0 && cella.getColonna() < COLONNE;
    }

    public boolean cellaOccupata(Coordinata cella) {
        for (Nave nave : navi) {
            if (nave.occupa(cella)) {
                return true;
            }
        }
        return false;
    }

    /** Controlla se una nave di una certa dimensione puo' essere piazzata a partire da una cella, con un certo orientamento. */
    public boolean puoPiazzare(int dimensione, Coordinata partenza, Orientamento orientamento) {
        for (int i = 0; i < dimensione; i++) {
            int riga = partenza.getRiga() + (orientamento == Orientamento.VERTICALE ? i : 0);
            int colonna = partenza.getColonna() + (orientamento == Orientamento.ORIZZONTALE ? i : 0);
            Coordinata cella = new Coordinata(riga, colonna);
            if (!dentroLimiti(cella) || cellaOccupata(cella)) {
                return false;
            }
        }
        return true;
    }

    public void piazzaNave(int dimensione, Coordinata partenza, Orientamento orientamento) {
        navi.add(new Nave(dimensione, partenza, orientamento));
    }

    /** Posiziona in modo casuale tutte le navi previste (usato per il campo della CPU). */
    public void piazzaNaviCasuali() {
        Random random = new Random();
        for (int dimensione : DIMENSIONE_NAVI) {
            boolean piazzata = false;
            while (!piazzata) {
                Orientamento orientamento = random.nextBoolean() ? Orientamento.ORIZZONTALE : Orientamento.VERTICALE;
                Coordinata partenza = new Coordinata(random.nextInt(RIGHE), random.nextInt(COLONNE));
                if (puoPiazzare(dimensione, partenza, orientamento)) {
                    piazzaNave(dimensione, partenza, orientamento);
                    piazzata = true;
                }
            }
        }
    }

    /**
     * Aggiunge una nave "di una cella" in una posizione libera.
     * Usato dalla schermata di posizionamento manuale, dove il giocatore
     * seleziona singole celle della griglia (non forme di navi vere e
     * proprie) fino a raggiungere il totale di celle richiesto.
     */
    public void aggiungiNaveManuale(Coordinata cella) {
        if (dentroLimiti(cella) && !cellaOccupata(cella)) {
            navi.add(new Nave(1, cella, Orientamento.ORIZZONTALE));
        }
    }

    /** Rimuove la nave presente in una cella (usato per deselezionare durante il posizionamento manuale). */
    public void rimuoviNaveInCella(Coordinata cella) {
        Iterator<Nave> it = navi.iterator();
        while (it.hasNext()) {
            if (it.next().occupa(cella)) {
                it.remove();
            }
        }
    }

    public boolean isColpita(Coordinata cella) {
        return colpiRicevuti.contains(cella);
    }

    /** Registra un colpo sulla griglia. Ritorna true se ha colpito una nave, false se acqua. */
    public boolean ricevutoColpo(Coordinata cella) {
        colpiRicevuti.add(cella);
        for (Nave nave : navi) {
            if (nave.occupa(cella)) {
                nave.colpisci(cella);
                return true;
            }
        }
        return false;
    }

    /** La partita su questa griglia e' persa quando tutte le navi presenti sono affondate. */
    public boolean tutteLeNaviAffondate() {
        if (navi.isEmpty()) {
            return false;
        }
        for (Nave nave : navi) {
            if (!nave.isAffondata()) {
                return false;
            }
        }
        return true;
    }
}
