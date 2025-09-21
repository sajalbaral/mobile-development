package com.example.tic_tac_toe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public enum Turn {
        X,
        O
    }
    private Turn firstTurn = Turn.X;
    private Turn currentTurn = Turn.X;
    private boolean gameOver = false;

    private TextView switchTurns;
    private Button a1, a2, a3, b1, b2, b3, c1, c2, c3;
    private Button[] cells;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        switchTurns = findViewById(R.id.turnSwitch);
        a1 = findViewById(R.id.a1);
        a2 = findViewById(R.id.a2);
        a3 = findViewById(R.id.a3);
        b1 = findViewById(R.id.b1);
        b2 = findViewById(R.id.b2);
        b3 = findViewById(R.id.b3);
        c1 = findViewById(R.id.c1);
        c2 = findViewById(R.id.c2);
        c3 = findViewById(R.id.c3);

        cells = new Button[]{a1,a2,a3, b1,b2,b3, c1,c2,c3};

        resetBoard();
    }

    private void resetBoard() {
        for (Button i : cells) {
            i.setText("");
        }
        gameOver = false;
        currentTurn = firstTurn;
        updateTurnLabel();
    }

    public void boardTapped(View v) {
        if(gameOver) return;

        Button b = (Button) v;

        //skips over cells that are already used
        if(!b.getText().toString().isEmpty()) return;

        String mark = (currentTurn == Turn.X) ? "X" : "O";
        b.setText(mark);

        if(hasWin(mark)) {
            Toast.makeText(this, "Winner: " + mark, Toast.LENGTH_SHORT).show();
            gameOver = true;
            return;
        }

        if(isBoardFull()) {
            Toast.makeText(this, "Draw", Toast.LENGTH_SHORT).show();
            gameOver = true;
            return;
        }

        currentTurn = (currentTurn == Turn.X) ? Turn.O : Turn.X;
        updateTurnLabel();

    }

    private void updateTurnLabel() {
        switchTurns.setText("Turn " + (currentTurn == Turn.X ? "X" : "O"));
    }

    private boolean isBoardFull() {
        for (Button c : cells) {
            if (c.getText().toString().isEmpty()) return false;
        }
        return true;
    }

    private boolean hasWin(String mark) {
        //rows
        if (same(a1,a2,a3,mark)) return true;
        if (same(b1,b2,b3,mark)) return true;
        if (same(c1,c2,c3,mark)) return true;

        //columns
        if (same(a1,b1,c1,mark)) return true;
        if (same(a2,b2,c2,mark)) return true;
        if (same(a3,b3,c3,mark)) return true;

        //diagonals
        if (same(a1,b2,c3,mark)) return true;
        if (same(a3,b2,c1,mark)) return true;

        return false;
    }

    private boolean same(Button a, Button b, Button c, String mark) {
        return mark.equals(a.getText().toString())
        && mark.equals(b.getText().toString())
        && mark.equals(c.getText().toString());
    }

    private void nextRound() {
        firstTurn = (firstTurn == Turn.X) ? Turn.O : Turn.X;
        resetBoard();
    }

    public void onRestartClicked(View v) {
        resetBoard();
    }
}