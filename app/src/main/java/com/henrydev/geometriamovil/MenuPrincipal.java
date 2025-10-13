package com.henrydev.geometriamovil;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuPrincipal extends AppCompatActivity {
    private Button btnCuadrado;
    private Button btnRectangulo;
    private Button btnTriangulo;
    private Button btnCirculo;
    private Button btnPentagono;
    private Button btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu_principal);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnCuadrado=findViewById(R.id.btnCuadrado);
        btnCuadrado.setOnClickListener(v ->{
            Intent intent=new Intent(MenuPrincipal.this,MainActivity.class);
            startActivity(intent);
        });

        btnRectangulo=findViewById(R.id.btnRectangulo);
        btnRectangulo.setOnClickListener(v ->{
            Intent intent=new Intent(MenuPrincipal.this,Rectangulo.class);
            startActivity(intent);
        });

        btnCirculo=findViewById(R.id.btnCirculo);
        btnCirculo.setOnClickListener(v ->{
            Intent intent=new Intent(MenuPrincipal.this,Circulo.class);
            startActivity(intent);
        });

        btnTriangulo=findViewById(R.id.btnTriangulo);
        btnTriangulo.setOnClickListener(v ->{
            Intent intent=new Intent(MenuPrincipal.this,Triangulo.class);
            startActivity(intent);
        });

        btnPentagono=findViewById(R.id.btnPentagono);
        btnPentagono.setOnClickListener(v ->{
            Intent intent=new Intent(MenuPrincipal.this,Pentagono.class);
            startActivity(intent);
        });

        btnSalir=findViewById(R.id.btnSalir);
        btnSalir.setOnClickListener(v->{
            finishAffinity();
        });
    }

}