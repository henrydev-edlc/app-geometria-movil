package com.henrydev.geometriamovil;
//referencias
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

public class MainActivity extends AppCompatActivity {

    //atributos EditText eTxLado;
    private EditText eTxLado;
    private TextView txtVwArea;
    private TextView txtVwPeri;
    private Button btnCalcular;
    private ImageView img_home;
    metodos_area_peri met=new metodos_area_peri();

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
        //aqui van las asociaciones
        eTxLado=findViewById(R.id.eTxLado);
        txtVwArea=findViewById(R.id.txtVwArea);
        txtVwPeri=findViewById(R.id.txtVwPeri);
        btnCalcular=findViewById(R.id.btnCalcular);

        img_home=findViewById(R.id.img_home);
        img_home.setOnClickListener(v -> {
            Intent intent=new Intent(MainActivity.this,MenuPrincipal.class);
            startActivity(intent);
        });

    }
    //aqui van los metodos
    /*
    public void calcular(View view){

    }
     */
    public void calcular(View view){
        if (!btnCalcular.getText().equals("Limpiar")){
            try {
                float lado=Float.parseFloat(eTxLado.getText().toString());
                float area=met.area_cuadrado(lado);
                float peri= met.peri_cuadrado(lado);

                txtVwArea.setText("Area: "+area);
                txtVwPeri.setText("Perimetro: "+peri);
                btnCalcular.setText("Limpiar");
            }catch (Exception e){
                Toast.makeText(this,"Llena todos los campos, por favor",Toast.LENGTH_SHORT).show();
            }
        }else{
            eTxLado.setText(null);
            txtVwArea.setText(null);
            txtVwPeri.setText(null);
            btnCalcular.setText("Calcular");
        }

    }
}