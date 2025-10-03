package com.example.tsdmh_7s21_252_amm_p1p4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText txtin1, txtin2;
    Button btnsumar, btnrestar, btnmultiplicar, btndividir, btncuadrado, btnn, btnraiz;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtin1 = findViewById(R.id.txtin1);
        txtin2 = findViewById(R.id.txtin2);
        btnsumar = findViewById(R.id.btnsumar);
        btnrestar = findViewById(R.id.btnrestar);
        btnmultiplicar = findViewById(R.id.btnmultiplicar);
        btndividir = findViewById(R.id.btndividir);
        btncuadrado = findViewById(R.id.btncuadrado);
        btnn = findViewById(R.id.btnn);
        btnraiz = findViewById(R.id.btnraiz);

    }
    public void onclicksumar(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        Intent intent = new Intent(this, Calculadora.class);
        intent.putExtra("Numero1", txtin1.getText().toString());
        intent.putExtra("Numero2", txtin2.getText().toString());
        intent.putExtra("Operacion", "+");
        intent.putExtra("Resultado", String.valueOf(num1+num2));
        startActivity(intent);
    }
    public void onclickrestar(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        Intent intent = new Intent(this, Calculadora.class);
        intent.putExtra("Numero1", txtin1.getText().toString());
        intent.putExtra("Numero2", txtin2.getText().toString());
        intent.putExtra("Operacion", "-");
        intent.putExtra("Resultado", String.valueOf(num1-num2));
        startActivity(intent);
    }
    public void onclickmultiplicar(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        Intent intent = new Intent(this, Calculadora.class);
        intent.putExtra("Numero1", txtin1.getText().toString());
        intent.putExtra("Numero2", txtin2.getText().toString());
        intent.putExtra("Operacion", "*");
        intent.putExtra("Resultado", String.valueOf(num1*num2));
        startActivity(intent);
    }
    public void onclickdividir(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        Intent intent = new Intent(this, Calculadora.class);
        intent.putExtra("Numero1", txtin1.getText().toString());
        intent.putExtra("Numero2", txtin2.getText().toString());
        intent.putExtra("Operacion", "/");
        intent.putExtra("Resultado", String.valueOf(num1/num2));
        startActivity(intent);
    }
    public void onclickcuadrado(View v){
        int num1;
        num1 = Integer.parseInt(txtin1.getText().toString());
        Intent intent = new Intent(this, Calculadora.class);
        intent.putExtra("Numero1", txtin1.getText().toString());
        intent.putExtra("Numero2", txtin2.getText().toString());
        intent.putExtra("Operacion", "^2");
        intent.putExtra("Resultado", String.valueOf(num1*num1));
        startActivity(intent);
    }
    public void onclickn(View v){
        int num1,num2;
        num1 = Integer.parseInt(txtin1.getText().toString());
        num2 = Integer.parseInt(txtin2.getText().toString());
        Intent intent = new Intent(this, Calculadora.class);
        intent.putExtra("Numero1", txtin1.getText().toString());
        intent.putExtra("Numero2", txtin2.getText().toString());
        intent.putExtra("Operacion", "^");
        intent.putExtra("Resultado", String.valueOf(Math.pow(num1,num2)));
        startActivity(intent);
    }
    public void onclickraiz(View v){
        int num2;
        num2 = Integer.parseInt(txtin2.getText().toString());
        Intent intent = new Intent(this, Calculadora.class);
        intent.putExtra("Numero1", txtin1.getText().toString());
        intent.putExtra("Numero2", txtin2.getText().toString());
        intent.putExtra("Operacion", "√");
        intent.putExtra("Resultado", String.valueOf(Math.sqrt(num2)));
        startActivity(intent);
    }
}