package com.henrydev.geometriamovil;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Triangulo extends AppCompatActivity {
    private EditText eTxLadoA;
    private EditText eTxLadoB;
    private EditText eTxLadoC;
    private TextView txtVwArea;
    private TextView txtVwPeri;
    private Button btnCalcular;
    private ImageView img_home;
    metodos_area_peri met=new metodos_area_peri();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_triangulo);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        eTxLadoA=findViewById(R.id.eTxLadoA);
        eTxLadoB=findViewById(R.id.eTxLadoB);
        eTxLadoC=findViewById(R.id.eTxLadoC);
        txtVwArea=findViewById(R.id.txtVwArea);
        txtVwPeri=findViewById(R.id.txtVwPeri);
        btnCalcular=findViewById(R.id.btnCalcular);

        img_home=findViewById(R.id.img_home);
        img_home.setOnClickListener(v ->{
            Intent intent=new Intent(Triangulo.this,MenuPrincipal.class);
            startActivity(intent);
        });
    }

    public void calcular(View view){
        if (!btnCalcular.getText().equals("Limpiar")){
            try {
                float ladoA=Float.parseFloat(eTxLadoA.getText().toString());
                float ladoB=Float.parseFloat(eTxLadoB.getText().toString());
                float ladoC=Float.parseFloat(eTxLadoC.getText().toString());

                float area=met.area_triangulo(ladoA,ladoB,ladoC);
                float peri= met.peri_triangulo(ladoA,ladoB,ladoC);

                txtVwArea.setText("Area: "+area);
                txtVwPeri.setText("Perimetro: "+peri);
                btnCalcular.setText("Limpiar");
            }catch (Exception e){
                Toast.makeText(this,"Llena todos los campos, por favor",Toast.LENGTH_SHORT).show();
            }
        }else{
            eTxLadoA.setText(null);
            eTxLadoB.setText(null);
            eTxLadoC.setText(null);
            txtVwArea.setText(null);
            txtVwPeri.setText(null);
            btnCalcular.setText("Calcular");
        }

    }
}