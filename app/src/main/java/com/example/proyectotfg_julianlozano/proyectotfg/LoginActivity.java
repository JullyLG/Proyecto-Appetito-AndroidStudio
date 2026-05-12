package com.example.proyectotfg_julianlozano.proyectotfg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proyectotfg_julianlozano.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;

public class LoginActivity extends DataBaseActivity {

    Button inisesion;
    EditText email1, contra1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inisesion=(Button) findViewById(R.id.inisesion);
        email1=(EditText) findViewById(R.id.email1);
        contra1=(EditText) findViewById(R.id.contra1);
        setVariable();
    }

    public void setVariable(){

        inisesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String semail1 = email1.getText().toString();
                String scontra1 =  contra1.getText().toString();
                String domicilio = getIntent().getStringExtra("domicilio");
                String nombreU = getIntent().getStringExtra("nombre");

                if(!semail1.isEmpty() && !scontra1.isEmpty()){
                    Mauth.signInWithEmailAndPassword(semail1, scontra1).addOnCompleteListener(LoginActivity.this, new OnCompleteListener<AuthResult>(){

                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if(task.isSuccessful()){
                                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                                intent.putExtra("domicilio", domicilio);
                                intent.putExtra("nombre", nombreU);
                                startActivity(intent);
                            }else{
                                Toast.makeText(LoginActivity.this, "Autenticacion Erronea, Si no dispone de una cuenta debera crearla", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                }else{
                    Toast.makeText(LoginActivity.this, "Introduzca Email y Contraseña", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
}