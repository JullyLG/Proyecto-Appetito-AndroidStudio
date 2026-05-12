package com.example.proyectotfg_julianlozano.proyectotfg.Adaptador;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.example.proyectotfg_julianlozano.R;
import com.example.proyectotfg_julianlozano.proyectotfg.DetallesComidaActivity;
import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Comidas;

import java.util.ArrayList;

public class MejoresValoradosAdap extends RecyclerView.Adapter<MejoresValoradosAdap.viewholder> {
    ArrayList<Comidas> items;
    Context context;

    public MejoresValoradosAdap(ArrayList<Comidas> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public MejoresValoradosAdap.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context= parent.getContext();
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_mejores_valorados,parent,false);
        return new viewholder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull MejoresValoradosAdap.viewholder holder, int position) {
        holder.tituloTxt.setText(items.get(position).getTitulo());
        holder.precioTxt.setText("$"+items.get(position).getPrecio());
        holder.tiempoTxt.setText(items.get(position).getTiempoDur()+"min");
        holder.estrellasTxt.setText(""+items.get(position).getPuntuacion());

        Glide.with(context)
                .load(items.get(position).getImagen())
                .transform(new CenterCrop(), new RoundedCorners(30))
                .into(holder.pic);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent= new Intent(context, DetallesComidaActivity.class);
                intent.putExtra("object", items.get(position));
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {
        TextView tituloTxt, precioTxt, estrellasTxt, tiempoTxt;
        ImageView pic;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            tituloTxt=itemView.findViewById(R.id.tituloTxt);
            precioTxt=itemView.findViewById(R.id.precioTxt);
            estrellasTxt=itemView.findViewById(R.id.estrellasTxt);
            tiempoTxt=itemView.findViewById(R.id.tiempoTxt);
            pic=itemView.findViewById(R.id.pic);
        }
    }
}
