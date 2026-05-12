package com.example.proyectotfg_julianlozano.proyectotfg;

import static android.content.ContentValues.TAG;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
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
import com.google.firebase.auth.FirebaseUser;

public class RegisterActivity extends DataBaseActivity {

    Button Registrar;
    EditText email, contra;
    EditText editTextDomicilio, editTextNombre;

    TextView textView7;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Registrar=(Button) findViewById(R.id.Registrar);
        email=(EditText) findViewById(R.id.email);
        contra=(EditText) findViewById(R.id.contra);
        editTextDomicilio=(EditText) findViewById(R.id.editTextDomicilio);
        editTextNombre=(EditText) findViewById(R.id.editTextNombre);
        textView7=(TextView) findViewById(R.id.textView7);
        setVariable();
        setVariable1();

    }

    private void setVariable(){
        Registrar.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View v) {
                String semail = email.getText().toString();
                String scontra = contra.getText().toString();
                String domicilio = editTextDomicilio.getText().toString();
                String nombreU = editTextNombre.getText().toString();


                Mauth.createUserWithEmailAndPassword(semail, scontra).addOnCompleteListener(RegisterActivity.this, new OnCompleteListener<AuthResult>(){

                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if(task.isSuccessful()){  //task.isComplete()
                            FirebaseUser user = task.getResult().getUser();
                            Log.i(TAG, "Usuario creado: " + user.getEmail()); //Log.i(TAG, "onComplete: ");
                            Toast.makeText(RegisterActivity.this, "Usuario creado: " + user.getEmail(), Toast.LENGTH_SHORT).show();
                            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                            intent.putExtra("domicilio", domicilio);
                            intent.putExtra("nombre", nombreU);
                            startActivity(intent);
                        }else{
                            Exception e = task.getException();
                            Log.i(TAG , "Error al crear usuario", e);  //+task.getException()
                            Toast.makeText(RegisterActivity.this, "Autenticacion Erronea" + e.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    }
                });


            }
        });

    }

    private void setVariable1() {
        textView7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });
    }
}