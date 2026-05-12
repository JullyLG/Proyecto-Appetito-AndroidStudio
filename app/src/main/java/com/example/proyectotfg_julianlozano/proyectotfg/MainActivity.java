package com.example.proyectotfg_julianlozano.proyectotfg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectotfg_julianlozano.R;
import com.example.proyectotfg_julianlozano.proyectotfg.Adaptador.CategoriaAdap;
import com.example.proyectotfg_julianlozano.proyectotfg.Adaptador.MejoresValoradosAdap;
import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Categoria;
import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Comidas;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity extends DataBaseActivity {

    ProgressBar progressBar, progressBar2;
    RecyclerView valoradosView;
    RecyclerView categoriaView;
    private ImageView botonsalir;
    private ImageView btnBuscar;
    private EditText textoBuscado;
    private ImageView carritoBoton;
    private TextView textView8, textView22;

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

        progressBar = (ProgressBar) findViewById(R.id.progressBar);
        progressBar2 = (ProgressBar) findViewById(R.id.progressBar2);
        valoradosView = (RecyclerView) findViewById(R.id.valoradosView);
        categoriaView = (RecyclerView) findViewById(R.id.categoriaView);
        botonsalir = (ImageView) findViewById(R.id.botonsalir);
        btnBuscar = (ImageView) findViewById(R.id.btnBuscar);
        textoBuscado = (EditText) findViewById(R.id.textoBuscado);
        carritoBoton = (ImageView) findViewById(R.id.carritoBoton);
        textView8 = (TextView) findViewById(R.id.textView8);
        textView22 = (TextView) findViewById(R.id.textView22);
        iniciarMjrValor();
        iniciarCategoria();
        setVariable();
        setVariable1();

    }

    private void setVariable() {
        botonsalir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
        });

        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String texto = textoBuscado.getText().toString();
                if(!texto.isEmpty()){
                    Intent intent = new Intent(MainActivity.this, ListaComidasActivity.class);
                    intent.putExtra("texto", texto);
                    intent.putExtra("Esbuscado", true);
                    startActivity(intent);
                }
            }
        });

        carritoBoton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, CarritoActivity.class));
            }
        });
    }

    private void setVariable1() {
        String nombreU = getIntent().getStringExtra("nombre");
        if (nombreU != null && !nombreU.isEmpty()) {
            textView8.setText(nombreU);
        }
        String domicilio = getIntent().getStringExtra("domicilio");
        if (domicilio != null && !domicilio.isEmpty()) {
            textView22.setText(domicilio);
        }
    }

    private void iniciarMjrValor() {
        DatabaseReference myRef=database.getReference("Comidas");
        ArrayList<Comidas> lista=new ArrayList<>();
        progressBar.setVisibility(View.VISIBLE);
        Query query = myRef.orderByChild("MejoresValorados").equalTo(true);
        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    for (DataSnapshot issue : snapshot.getChildren()){
                        lista.add(issue.getValue(Comidas.class));
                    }
                    if (lista.size() > 0){
                        valoradosView.setLayoutManager(new LinearLayoutManager(MainActivity.this, LinearLayoutManager.HORIZONTAL, false));
                        RecyclerView.Adapter adapter = new MejoresValoradosAdap(lista);
                        valoradosView.setAdapter(adapter);
                    }
                    progressBar.setVisibility(View.GONE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }


    private void iniciarCategoria() {
        DatabaseReference myRef=database.getReference("Categoria");
        ArrayList<Categoria> lista=new ArrayList<>();
        progressBar2.setVisibility(View.VISIBLE);

        myRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    for (DataSnapshot issue : snapshot.getChildren()){
                        lista.add(issue.getValue(Categoria.class));
                    }
                    if (lista.size() > 0){
                        categoriaView.setLayoutManager(new GridLayoutManager(MainActivity.this, 4));
                        RecyclerView.Adapter adapter = new CategoriaAdap(lista);
                        categoriaView.setAdapter(adapter);
                    }
                    progressBar2.setVisibility(View.GONE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}