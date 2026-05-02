package com.example.suma;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    EditText txtNumero1, txtNumero2;
    TextView lblResultado;
    Button btnSumar, btnRestar, btnMultiplicar, btnDividir, btnRaiz, btnLimpiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNumero1 = findViewById(R.id.txtNumero1);
        txtNumero2 = findViewById(R.id.txtNumero2);
        lblResultado = findViewById(R.id.lblResultado);

        btnSumar = findViewById(R.id.btnSumar);
        btnRestar = findViewById(R.id.btnRestar);
        btnMultiplicar = findViewById(R.id.btnMultiplicar);
        btnDividir = findViewById(R.id.btnDividir);
        btnRaiz = findViewById(R.id.btnRaiz);
        btnLimpiar = findViewById(R.id.btnLimpiar);

        btnSumar.setOnClickListener(this);
        btnRestar.setOnClickListener(this);
        btnMultiplicar.setOnClickListener(this);
        btnDividir.setOnClickListener(this);
        btnRaiz.setOnClickListener(this);
        btnLimpiar.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnLimpiar) {
            txtNumero1.setText("");
            txtNumero2.setText("");
            lblResultado.setText("Resultado:");
            txtNumero1.requestFocus();
            return;
        }

        if (v.getId() == R.id.btnRaiz) {
            calcularRaiz();
            return;
        }

        if (txtNumero1.getText().toString().trim().isEmpty() || txtNumero2.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Ingrese los dos numeros", Toast.LENGTH_SHORT).show();
            return;
        }

        double n1 = Double.parseDouble(txtNumero1.getText().toString());
        double n2 = Double.parseDouble(txtNumero2.getText().toString());
        double resultado = 0;
        String operacion = "";

        if (v.getId() == R.id.btnSumar) {
            resultado = n1 + n2;
            operacion = "Suma";
        } else if (v.getId() == R.id.btnRestar) {
            resultado = n1 - n2;
            operacion = "Resta";
        } else if (v.getId() == R.id.btnMultiplicar) {
            resultado = n1 * n2;
            operacion = "Multiplicacion";
        } else if (v.getId() == R.id.btnDividir) {
            if (n2 == 0) {
                Toast.makeText(this, "No se puede dividir entre cero", Toast.LENGTH_SHORT).show();
                return;
            }
            resultado = n1 / n2;
            operacion = "Division";
        }

        lblResultado.setText(operacion + ": " + resultado);
    }

    private void calcularRaiz() {
        if (txtNumero1.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Ingrese el primer numero", Toast.LENGTH_SHORT).show();
            return;
        }

        double n1 = Double.parseDouble(txtNumero1.getText().toString());

        if (n1 < 0) {
            Toast.makeText(this, "No se puede sacar raiz de un numero negativo", Toast.LENGTH_SHORT).show();
            return;
        }

        double resultado = Math.sqrt(n1);
        lblResultado.setText("Raiz cuadrada: " + resultado);
    }
}
