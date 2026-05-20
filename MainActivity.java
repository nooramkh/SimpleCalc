package com.nooraabumakhada.simplecalc;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private EditText editNum1, editNum2;
    private TextView textResult;
    private double resultValue = 0.0;
    private String operationType = "";
    private int currentTextColor = Color.BLACK;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editNum1 = findViewById(R.id.editTextNum1);
        editNum2 = findViewById(R.id.editTextNum2);
        textResult = findViewById(R.id.textViewResult);


        if (savedInstanceState != null) {
            resultValue = savedInstanceState.getDouble("RES_VAL");
            operationType = savedInstanceState.getString("OP_TYPE");
            currentTextColor = savedInstanceState.getInt("TXT_COLOR");
            textResult.setText(String.valueOf(resultValue));
            textResult.setTextColor(currentTextColor);
        }


        setupButton(R.id.btn_add, "+", R.color.colorAdd, "Addition");
        setupButton(R.id.btn_sub, "-", R.color.colorSub, "Subtraction");
        setupButton(R.id.btn_mul, "*", R.color.colorMul, "Multiplication");
        setupButton(R.id.btn_div, "/", R.color.colorDiv, "Division");


        textResult.setOnClickListener(v -> {
            String n1 = editNum1.getText().toString();
            String n2 = editNum2.getText().toString();
            if (!n1.isEmpty() && !n2.isEmpty()) {
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("NUMBER_1", n1);
                intent.putExtra("NUMBER_2", n2);
                intent.putExtra("FINAL_RESULT", String.valueOf(resultValue));
                intent.putExtra("OP_NAME", operationType);
                startActivity(intent);
            } else {
                Toast.makeText(this, "Please enter numbers", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void setupButton(int id, String op, int colorResId, String opName) {
        findViewById(id).setOnClickListener(v -> {
            try {
                double n1 = Double.parseDouble(editNum1.getText().toString());
                double n2 = Double.parseDouble(editNum2.getText().toString());

                switch (op) {
                    case "+": resultValue = n1 + n2; break;
                    case "-": resultValue = n1 - n2; break;
                    case "*": resultValue = n1 * n2; break;
                    case "/":
                        if (n2 != 0) resultValue = n1 / n2;
                        else { Toast.makeText(this, "Division by zero!", Toast.LENGTH_SHORT).show(); return; }
                        break;
                }
                operationType = opName;
                currentTextColor = ContextCompat.getColor(this, colorResId);
                textResult.setText(String.valueOf(resultValue));
                textResult.setTextColor(currentTextColor);
            } catch (Exception e) {
                Toast.makeText(this, "Invalid Input", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putDouble("RES_VAL", resultValue);
        outState.putString("OP_TYPE", operationType);
        outState.putInt("TXT_COLOR", currentTextColor);
    }
}