package com.example.proyectotfg_julianlozano.proyectotfg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.proyectotfg_julianlozano.R;
import com.example.proyectotfg_julianlozano.proyectotfg.Adaptador.CarritoAdap;
import com.example.proyectotfg_julianlozano.proyectotfg.Helper.ChangeNumberItemsListener;
import com.example.proyectotfg_julianlozano.proyectotfg.Helper.ManagmentCart;

public class CarritoActivity extends DataBaseActivity {

    private RecyclerView.Adapter adapter;
    private ManagmentCart managmentCart;
    private ImageView botonAtras;
    private double iva;
    private TextView vacioTxt;
    private ScrollView scrollViewCarrito;
    private RecyclerView comprasView;

    private TextView totalTxt;
    private TextView ivaTxt;
    private TextView envioTxt;
    private TextView totalFinalTxt;
    private Button compraBoton;


    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_carrito);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        botonAtras=(ImageView) findViewById(R.id.botonAtras);
        vacioTxt=(TextView) findViewById(R.id.vacioTxt);
        scrollViewCarrito=(ScrollView) findViewById(R.id.scrollViewCarrito);
        comprasView=(RecyclerView) findViewById(R.id.comprasView);
        totalTxt=(TextView) findViewById(R.id.totalTxt);
        ivaTxt=(TextView) findViewById(R.id.ivaTxt);
        envioTxt=(TextView) findViewById(R.id.envioTxt);
        totalFinalTxt=(TextView) findViewById(R.id.totalFinalTxt);
        compraBoton=(Button) findViewById(R.id.compraBoton); 

        managmentCart=new ManagmentCart(this);
        setVariable();
        calcCarrito();
        initList();
        setVariable1();
    }

    private void setVariable1() {

        compraBoton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String pTotal = totalTxt.getText().toString();
                String ivaTotal = ivaTxt.getText().toString();
                String envioTotal = envioTxt.getText().toString();
                String finalTotal = totalFinalTxt.getText().toString();

                Intent intent = new Intent(CarritoActivity.this,
                        ResumenPedidoActivity.class);
                intent.putExtra("pTotal", pTotal);
                intent.putExtra("ivaTotal", ivaTotal);
                intent.putExtra("envioTotal", envioTotal);
                intent.putExtra("finalTotal", finalTotal);
                startActivity(intent);
            }
        });
    }

    private void initList() {
        if (managmentCart.getListCart().isEmpty()){
            vacioTxt.setVisibility(View.VISIBLE);
            scrollViewCarrito.setVisibility(View.GONE);
        }else{
            vacioTxt.setVisibility(View.GONE);
            scrollViewCarrito.setVisibility(View.VISIBLE);
        }

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        comprasView.setLayoutManager(linearLayoutManager);
        adapter=new CarritoAdap(managmentCart.getListCart(), this, new ChangeNumberItemsListener() {
            @Override
            public void change() {
                calcCarrito();
            }
        });
        comprasView.setAdapter(adapter);
    }

    private void calcCarrito() {
        double porcentajeIVA=0.02;
        double envio=10;

        iva = Math.round(managmentCart.getTotalFee() * porcentajeIVA * 100.0) / 100;
        double total = Math.round((managmentCart.getTotalFee() + iva + envio) * 100) / 100;
        double producTotal = Math.round(managmentCart.getTotalFee() * 100) / 100;

        totalTxt.setText("$" + producTotal);
        ivaTxt.setText("$" + iva);
        envioTxt.setText("$" + envio);
        totalFinalTxt.setText("$" + total);
    }

    private void setVariable() {

        botonAtras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}