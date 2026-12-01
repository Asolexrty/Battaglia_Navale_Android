package com.example.battaglia_navale;

/**
 * Rappresenta una partita in corso: il nome del giocatore, il turno
 * corrente e i due campi di battaglia (quello del giocatore e quello
 * della CPU). Le classi grafiche parlano solo con questa classe, che a
 * sua volta delega la logica di gioco vera e propria a Griglia e CPU.
 */
public class Partita {

    private String player;
    private int turno;

    private final Griglia campoPlayer;
    private final Griglia campoComputer;
    private final CPU cpu;

    private Coordinata ultimoColpoCPU;

    public Partita() {
        this.player = "";
        this.turno = 1;
        this.campoPlayer = new Griglia();
        this.campoComputer = new Griglia();
        this.campoComputer.piazzaNaviCasuali();
        this.cpu = new CPU();
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public int getTurno() {
        return turno;
    }

    public void incrementaTurno() {
        turno++;
    }

    public Griglia getCampoPlayer() {
        return campoPlayer;
    }

    public Griglia getCampoComputer() {
        return campoComputer;
    }

    /** Il giocatore spara su una cella del campo della CPU. Ritorna true se ha colpito una nave. */
    public boolean sparaSuComputer(Coordinata cella) {
        return campoComputer.ricevutoColpo(cella);
    }

    /** Esegue il turno della CPU: sceglie una cella e la colpisce sul campo del giocatore. */
    public boolean turnoCPU() {
        ultimoColpoCPU = cpu.scegliColpo(campoPlayer);
        return campoPlayer.ricevutoColpo(ultimoColpoCPU);
    }

    public Coordinata getUltimoColpoCPU() {
        return ultimoColpoCPU;
    }

    public boolean haVintoPlayer() {
        return campoComputer.tutteLeNaviAffondate();
    }

    public boolean haVintoCPU() {
        return campoPlayer.tutteLeNaviAffondate();
    }
}
