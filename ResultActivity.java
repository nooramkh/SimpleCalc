package com.nooraabumakhada.simplecalc;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        TextView tv = new TextView(this);
        tv.setTextSize(22);
        tv.setPadding(40, 40, 40, 40);


        String n1 = getIntent().getStringExtra("NUMBER_1");
        String n2 = getIntent().getStringExtra("NUMBER_2");
        String res = getIntent().getStringExtra("FINAL_RESULT");
        String op = getIntent().getStringExtra("OP_NAME");


        tv.setText("Calculation Details:\n\n" +
                "First Number: " + n1 + "\n" +
                "Second Number: " + n2 + "\n" +
                "Operation: " + op + "\n" +
                "Result: " + res);

        setContentView(tv);
    }
}