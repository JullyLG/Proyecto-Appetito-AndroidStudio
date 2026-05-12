package com.example.proyectotfg_julianlozano.proyectotfg;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.proyectotfg_julianlozano.R;
import com.example.proyectotfg_julianlozano.proyectotfg.Helper.ManagmentCart;
import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Comidas;

public class DetallesComidaActivity extends DataBaseActivity {

    private Comidas object;
    private ManagmentCart managmentCart;
    private int num=1;
    private ImageView botonAtras;
    private ImageView imagen;
    private TextView precioTxt;
    private TextView tituloTxt;
    private TextView descripcionTxt;
    private TextView ratingTxt;
    private RatingBar ratingBar;
    private TextView totalTxt;

    private TextView botonMas;
    private TextView botonMenos;

    private TextView numTxt;

    private AppCompatButton botonAgregar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalles_comida);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        botonAtras= (ImageView) findViewById(R.id.botonAtras);
        imagen= (ImageView) findViewById(R.id.imagen);
        precioTxt= (TextView) findViewById(R.id.precioTxt);
        tituloTxt= (TextView) findViewById(R.id.tituloTxt);
        descripcionTxt= (TextView) findViewById(R.id.descripcionTxt);
        ratingTxt= (TextView) findViewById(R.id.ratingTxt);
        totalTxt= (TextView) findViewById(R.id.totalTxt);
        ratingBar= (RatingBar) findViewById(R.id.ratingBar);
        botonMas= (TextView) findViewById(R.id.botonMas);
        botonMenos= (TextView) findViewById(R.id.botonMenos);
        botonAgregar= (AppCompatButton) findViewById(R.id.botonAgregar);

        getIntentExtra();
        setVariable();
    }

    private void setVariable() {
        managmentCart=new ManagmentCart(this);
        botonAtras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        Glide.with(DetallesComidaActivity.this)
                .load(object.getImagen())
                .into(imagen);

        precioTxt.setText("$" + object.getPrecio());
        tituloTxt.setText(object.getTitulo());
        descripcionTxt.setText(object.getDescripcion());
        ratingTxt.setText(object.getPuntuacion() + " Puntuacion");
        ratingBar.setRating((float) object.getPuntuacion());
        totalTxt.setText(num * object.getPrecio() + "$");

        botonMas.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                num=num+1;
                numTxt.setText(numTxt+" ");
                totalTxt.setText("$"+(num* object.getPrecio()));
            }
        });

        botonMenos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (num>1){
                    num=num-1;
                    numTxt.setText(num+"");
                    totalTxt.setText("$"+(num*object.getPrecio()));
                }
            }
        });

        botonAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                object.setNumeroDeProd(num);
                managmentCart.insertFood(object);
            }
        });
    }

    private void getIntentExtra() {

        object= (Comidas) getIntent().getSerializableExtra("object");
    }
}