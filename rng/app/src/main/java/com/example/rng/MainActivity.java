package com.example.rng;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Random;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    SeekBar seekBar;
    TextView progressText;
    ImageView leftImg;
    ImageView rightImg;
    TextView numberGen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        progressText = findViewById(R.id.progressText);
        seekBar = findViewById(R.id.seekBar);
        leftImg = findViewById(R.id.leftImg);
        rightImg = findViewById(R.id.rightImg);
        numberGen = findViewById(R.id.numberGen);

        leftImg.setVisibility(View.GONE);
        rightImg.setVisibility(View.GONE);

        int[] diceImg = new int[]{
                R.drawable.dice1,
                R.drawable.dice2,
                R.drawable.dice3,
                R.drawable.dice4,
                R.drawable.dice5,
                R.drawable.dice6,
        };

        getSeekBar();

        findViewById(R.id.go).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int rng = getRNG();
                int index = (rng - 1) % diceImg.length;
                if(rng <= 6) {
                    numberGen.setText("Generated: " + rng);
                    leftImg.setVisibility(View.GONE);
                    rightImg.setVisibility(View.VISIBLE);
                    rightImg.setImageResource(diceImg[index]);
                }else if(rng > 6){
                    numberGen.setText("Generated: " + rng);
                    rightImg.setVisibility(View.VISIBLE);
                    rightImg.setImageResource(diceImg[5]);
                    leftImg.setVisibility(View.VISIBLE);
                    leftImg.setImageResource(diceImg[rng - 7]);
                }
            }
        });

        findViewById(R.id.reset).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                leftImg.setVisibility(View.GONE);
                rightImg.setVisibility(View.GONE);
                seekBar.setProgress(7);
                numberGen.setText("");
            }
        });
    }

    public void getSeekBar() {
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                progressText.setText("Progress from 1 to " + String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }

    private int getRNG() {
        int max = Math.max(seekBar.getProgress(), 1);
        Random rand = new Random();
        int randomNum = rand.nextInt((max - 1) + 1) + 1;
        return randomNum;
    }
}