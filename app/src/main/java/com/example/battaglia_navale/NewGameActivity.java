package com.example.battaglia_navale;

import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class NewGameActivity extends AppCompatActivity {

    private Partita partita;
    private final Button[][] bottoniComputer = new Button[Griglia.RIGHE][Griglia.COLONNE];
    private final Button[][] bottoniPlayer = new Button[Griglia.RIGHE][Griglia.COLONNE];
    private TextView txtTurno;
    private TextView txtColpi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_newgame);

        partita = GestorePartita.partita;
        txtTurno = findViewById(R.id.txtTurno);
        txtColpi = findViewById(R.id.txtColpi);

        GridLayout grigliaComputer = findViewById(R.id.grigliaComputer);
        GridLayout grigliaPlayer = findViewById(R.id.grigliaPlayer);

        creaGriglia(grigliaComputer, bottoniComputer, true);
        creaGriglia(grigliaPlayer, bottoniPlayer, false);
        mostraNaviPlayer();
        aggiornaTurno();
    }

    // costruisce una griglia 10x10 con lettere (colonne) e numeri (righe)
    private void creaGriglia(GridLayout griglia, Button[][] bottoni, boolean cliccabile) {
        griglia.removeAllViews();
        griglia.setRowCount(Griglia.RIGHE + 1);
        griglia.setColumnCount(Griglia.COLONNE + 1);

        int lato = getResources().getDisplayMetrics().widthPixels / (Griglia.COLONNE + 1);

        for (int i = 0; i <= Griglia.RIGHE; i++) {
            for (int j = 0; j <= Griglia.COLONNE; j++) {
                if (i == 0 && j == 0) {
                    aggiungi(griglia, etichetta(""), lato);
                } else if (i == 0) {
                    aggiungi(griglia, etichetta(String.valueOf((char) ('A' + j - 1))), lato);
                } else if (j == 0) {
                    aggiungi(griglia, etichetta(String.valueOf(i)), lato);
                } else {
                    final int riga = i - 1;
                    final int colonna = j - 1;

                    Button btn = new Button(this);
                    btn.setMinWidth(0);
                    btn.setMinHeight(0);
                    btn.setMinimumWidth(0);
                    btn.setMinimumHeight(0);
                    btn.setPadding(0, 0, 0, 0);
                    btn.setBackgroundColor(Color.LTGRAY);
                    bottoni[riga][colonna] = btn;

                    if (cliccabile) {
                        btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                spara(riga, colonna);
                            }
                        });
                    } else {
                        btn.setEnabled(false);
                    }
                    aggiungi(griglia, btn, lato);
                }
            }
        }
    }

    private TextView etichetta(String testo) {
        TextView tv = new TextView(this);
        tv.setText(testo);
        tv.setGravity(Gravity.CENTER);
        return tv;
    }

    private void aggiungi(GridLayout griglia, View view, int lato) {
        GridLayout.LayoutParams p = new GridLayout.LayoutParams();
        p.width = lato - 2;
        p.height = lato - 2;
        p.setMargins(1, 1, 1, 1);
        griglia.addView(view, p);
    }

    // colora di verde le navi del giocatore
    private void mostraNaviPlayer() {
        for (int r = 0; r < Griglia.RIGHE; r++) {
            for (int c = 0; c < Griglia.COLONNE; c++) {
                if (partita.getCampoPlayer().cellaOccupata(new Coordinata(r, c))) {
                    bottoniPlayer[r][c].setBackgroundColor(Color.GREEN);
                }
            }
        }
    }

    private void spara(int riga, int colonna) {
        Button btn = bottoniComputer[riga][colonna];
        boolean colpito = partita.sparaSuComputer(new Coordinata(riga, colonna));
        String cella = (char) ('A' + colonna) + " " + (riga + 1);

        if (colpito) {
            btn.setBackgroundColor(Color.RED);
            txtColpi.append("Colpito in " + cella + "\n");
        } else {
            btn.setBackgroundColor(Color.BLUE);
            txtColpi.append("Acqua in " + cella + "\n");
        }
        btn.setEnabled(false);
        partita.incrementaTurno();

        if (!controllaVittoria()) {
            turnoCPU();
        }
    }

    private void turnoCPU() {
        boolean colpito = partita.turnoCPU();
        Coordinata ultimo = partita.getUltimoColpoCPU();
        Button btn = bottoniPlayer[ultimo.getRiga()][ultimo.getColonna()];
        String cella = (char) ('A' + ultimo.getColonna()) + " " + (ultimo.getRiga() + 1);

        if (colpito) {
            btn.setBackgroundColor(Color.RED);
            txtColpi.append("CPU ha colpito " + cella + "\n");
        } else {
            btn.setBackgroundColor(Color.BLUE);
            txtColpi.append("CPU in acqua: " + cella + "\n");
        }
        aggiornaTurno();
        controllaVittoria();
    }

    private void aggiornaTurno() {
        txtTurno.setText("Turno " + partita.getTurno() + " - " + partita.getPlayer());
    }

    private boolean controllaVittoria() {
        if (partita.haVintoPlayer()) {
            mostraFine("Hai vinto!", partita.getPlayer() + ", tutte le navi nemiche sono affondate!");
            return true;
        }
        if (partita.haVintoCPU()) {
            mostraFine("Hai perso!", "La CPU ha affondato tutte le tue navi!");
            return true;
        }
        return false;
    }

    private void mostraFine(String titolo, String messaggio) {
        new AlertDialog.Builder(this)
                .setTitle(titolo)
                .setMessage(messaggio)
                .setCancelable(false)
                .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        finish();
                    }
                })
                .show();
    }
}