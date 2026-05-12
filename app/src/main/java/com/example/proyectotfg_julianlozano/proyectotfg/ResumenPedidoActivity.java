package com.example.proyectotfg_julianlozano.proyectotfg;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.proyectotfg_julianlozano.R;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

public class ResumenPedidoActivity extends AppCompatActivity {

    private TextView textView34, textView35, textView36, textView37;
    private TextView textView40;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_resumen_pedido);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView40 = (TextView) findViewById(R.id.textView40);
        cambiarEstado();

        TextView textView34 = findViewById(R.id.textView34);
        String pTotal = getIntent().getStringExtra("pTotal");
        if (pTotal != null && !pTotal.isEmpty()) {
            textView34.setText(pTotal);
        }

        TextView textView35 = findViewById(R.id.textView36);
        String ivaTotal = getIntent().getStringExtra("ivaTotal");
        if (ivaTotal != null && !ivaTotal.isEmpty()) {
            textView35.setText(ivaTotal);
        }

        TextView textView36 = findViewById(R.id.textView35);
        String envioTotal = getIntent().getStringExtra("envioTotal");
        if (envioTotal != null && !envioTotal.isEmpty()) {
            textView36.setText(envioTotal);
        }

        TextView textView37 = findViewById(R.id.textView37);
        String finalTotal = getIntent().getStringExtra("finalTotal");
        if (finalTotal != null && !finalTotal.isEmpty()) {
            textView37.setText(finalTotal);
        }

    }

    private void cambiarEstado() {
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        String pedidoId = "pedido001";

        DocumentReference pedidoRef = db.collection("pedidos").document(pedidoId);

        pedidoRef.addSnapshotListener((snapshot, e)-> {
            if (e != null) {
                Log.w("Firestore", "Error al escuchar cambios", e);
                return;
            }
            if (snapshot != null && snapshot.exists()) {
                String estado = snapshot.getString("estado");
                if (estado != null) textView40.setText(estado);
            }
        });

    }

}