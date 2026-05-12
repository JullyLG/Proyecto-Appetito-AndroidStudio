package com.example.proyectotfg_julianlozano.proyectotfg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proyectotfg_julianlozano.R;

public class IntroActivity extends AppCompatActivity {

    Button IniciarSesion, Registrate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_intro);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        IniciarSesion=(Button) findViewById(R.id.IniciarSesion);
        Registrate=(Button) findViewById(R.id.Registrate);
        setVariable();
    }


    private void setVariable(){

        IniciarSesion.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                // Acción del botón Iniciar sesion
                Intent intent = new Intent(IntroActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        Registrate.setOnClickListener(new View.OnClickListener(){


            @Override
            public void onClick(View v) {
                // Acción del botón Registrarse
                Intent intent = new Intent(IntroActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
}