package com.example.tip_calc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    EditText billAmount;
    TextView finalTotal;
    TextView showTip;
    Button clear;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.billAmount);
        finalTotal = findViewById(R.id.finalTotal);
        clear = findViewById(R.id.clear);
        showTip = findViewById(R.id.showTip);

        findViewById(R.id.button10).setOnClickListener(this);
        findViewById(R.id.button15).setOnClickListener(this);
        findViewById(R.id.button18).setOnClickListener(this);
        findViewById(R.id.billAmount).setOnClickListener(this);
        findViewById(R.id.clear).setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        String billAmountStr = billAmount.getText().toString();

        if(!billAmountStr.isEmpty()) {
            double bill = Double.parseDouble(billAmountStr);
            double tip = 0;

            if(v.getId() == R.id.button10) {
                tip = bill * .10;
                showTip.setText("10");
            }else if(v.getId() == R.id.button15) {
                tip = bill * .15;
                showTip.setText("15");
            } else if (v.getId() == R.id.button18) {
                tip = bill * .18;
                showTip.setText("18");
            }

            double total = bill + tip;
            finalTotal.setText(String.format("%.2f",total));

            if(v.getId() == R.id.clear) {
                billAmount.setText("");
                finalTotal.setText("");
                showTip.setText("");
            }
        }
    }
}