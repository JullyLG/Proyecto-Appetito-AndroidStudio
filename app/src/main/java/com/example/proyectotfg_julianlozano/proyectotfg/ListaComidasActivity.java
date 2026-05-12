package com.example.proyectotfg_julianlozano.proyectotfg;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectotfg_julianlozano.R;
import com.example.proyectotfg_julianlozano.proyectotfg.Adaptador.ListaComidasAdap;
import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Comidas;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class ListaComidasActivity extends DataBaseActivity {

    private RecyclerView.Adapter listaAdapter;
    private int categoriaId;
    private String categoriaNombre;
    private String busqueda;
    private boolean esBuscado;
    private TextView tituloTxt;
    private ImageView botonAtras;
    private ProgressBar progressBar4;
    private RecyclerView comidasView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista_comidas);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tituloTxt=(TextView) findViewById(R.id.tituloTxt);
        botonAtras=(ImageView) findViewById(R.id.botonAtras);
        progressBar4=(ProgressBar) findViewById(R.id.progressBar4);
        comidasView=(RecyclerView) findViewById(R.id.comidasView);

        getIntentExtra();
        initList();

    }


    private void initList() {
        DatabaseReference myRef=database.getReference("Comidas");
        progressBar4.setVisibility(View.VISIBLE);
        ArrayList<Comidas> lista=new ArrayList<>();

        Query query;
        if (esBuscado){
            query=myRef.orderByChild("Titulo").startAt(busqueda).endAt(busqueda+'\uf8ff');
        }else{
            query=myRef.orderByChild("IdCateg").equalTo(categoriaId);
        }
        query.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                if (snapshot.exists()){
                    for (DataSnapshot issue : snapshot.getChildren()){
                        lista.add(issue.getValue(Comidas.class));
                    }
                    if(lista.size()>0){
                        comidasView.setLayoutManager(new GridLayoutManager(ListaComidasActivity.this,2));
                        listaAdapter=new ListaComidasAdap(lista);
                        comidasView.setAdapter(listaAdapter);
                    }
                    progressBar4.setVisibility(View.GONE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    private void getIntentExtra() {
        categoriaId = getIntent().getIntExtra("IdCategoria", 0);
        categoriaNombre = getIntent().getStringExtra("CatNombre");
        busqueda = getIntent().getStringExtra("texto");
        esBuscado = getIntent().getBooleanExtra("Esbuscado", false);

        tituloTxt.setText(categoriaNombre);
        botonAtras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}