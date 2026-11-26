package com.example.sci_cal_diy;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private double firstNumber = 0;
    private String currentOperator = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        TextView expressionDisplay = findViewById(R.id.expressionDisplay);

        TextView calculatorDisplay = findViewById(R.id.calculatorDisplay);

        Button button1 = findViewById(R.id.button1);
        Button button2 = findViewById(R.id.button2);
        Button button3 = findViewById(R.id.button3);
        Button button4 = findViewById(R.id.button4);
        Button button5 = findViewById(R.id.button5);
        Button button6 = findViewById(R.id.button6);
        Button button7 = findViewById(R.id.button7);
        Button button8 = findViewById(R.id.button8);
        Button button9 = findViewById(R.id.button9);
        Button button0 = findViewById(R.id.button0);
        Button buttonClear = findViewById(R.id.buttonClear);
        Button buttonBackspace = findViewById(R.id.buttonBackspace);
        Button buttonAdd = findViewById(R.id.buttonAdd);
        Button buttonSubtract = findViewById(R.id.buttonSubtract);
        Button buttonMultiply = findViewById(R.id.buttonMultiply);
        Button buttonDivide = findViewById(R.id.buttonDivide);

        buttonClear.setOnClickListener(v -> {
            calculatorDisplay.setText("");
        });

        buttonBackspace.setOnClickListener(v -> {
            String currentText = calculatorDisplay.getText().toString();

            if (!currentText.isEmpty()) {
                calculatorDisplay.setText(
                        currentText.substring(0, currentText.length() - 1)
                );
            }
        });

        buttonAdd.setOnClickListener(v -> {
            firstNumber = Double.parseDouble(
                    calculatorDisplay.getText().toString()
            );

            currentOperator = "+";

            expressionDisplay.setText(
                    String.valueOf(firstNumber) + " +"
            );

            calculatorDisplay.setText("");
        });

        buttonSubtract.setOnClickListener(v -> {
            firstNumber = Double.parseDouble(
                    calculatorDisplay.getText().toString()
            );

            currentOperator = "-";

            expressionDisplay.setText(
                    String.valueOf(firstNumber) + " -"
            );

            calculatorDisplay.setText("");
        });

        buttonMultiply.setOnClickListener(v -> {
            firstNumber = Double.parseDouble(
                    calculatorDisplay.getText().toString()
            );

            currentOperator = "*";

            expressionDisplay.setText(
                    String.valueOf(firstNumber) + " ×"
            );

            calculatorDisplay.setText("");
        });

        buttonDivide.setOnClickListener(v -> {
            firstNumber = Double.parseDouble(
                    calculatorDisplay.getText().toString()
            );

            currentOperator = "/";

            expressionDisplay.setText(
                    String.valueOf(firstNumber) + " ÷"
            );

            calculatorDisplay.setText("");
        });

        Button buttonEquals = findViewById(R.id.buttonEquals);

        buttonEquals.setOnClickListener(v -> {
            double secondNumber = Double.parseDouble(
                    calculatorDisplay.getText().toString()
            );

            double result = 0;

            if (currentOperator.equals("+")) {
                result = firstNumber + secondNumber;
            }

            else if (currentOperator.equals("-")) {
                result = firstNumber - secondNumber;
            }

            else if (currentOperator.equals("*")) {
                result = firstNumber * secondNumber;
            }
            else if (currentOperator.equals("/")) {
                if (secondNumber == 0) {
                    calculatorDisplay.setText("Error");
                    return;
                }

                result = firstNumber / secondNumber;
            }

            calculatorDisplay.setText(String.valueOf(result));
            expressionDisplay.setText(
                    String.valueOf(firstNumber) + " " + currentOperator + " " + String.valueOf(secondNumber)
            );
        });

        button1.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("1");
            } else {
                calculatorDisplay.append("1");
            }
        });

        button2.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("2");
            } else {
                calculatorDisplay.append("2");
            }
        });

        button3.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("3");
            } else {
                calculatorDisplay.append("3");
            }
        });

        button4.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("4");
            } else {
                calculatorDisplay.append("4");
            }
        });

        button5.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("5");
            } else {
                calculatorDisplay.append("5");
            }
        });

        button6.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("6");
            } else {
                calculatorDisplay.append("6");
            }
        });

        button7.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("7");
            } else {
                calculatorDisplay.append("7");
            }
        });

        button8.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("8");
            } else {
                calculatorDisplay.append("8");
            }
        });

        button9.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("9");
            } else {
                calculatorDisplay.append("9");
            }
        });

        button0.setOnClickListener(v -> {
            if (calculatorDisplay.getText().toString().equals("0")) {
                calculatorDisplay.setText("0");
            } else {
                calculatorDisplay.append("0");
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}