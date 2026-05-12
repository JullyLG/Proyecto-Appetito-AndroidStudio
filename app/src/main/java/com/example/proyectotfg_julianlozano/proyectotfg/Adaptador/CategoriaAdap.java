package com.example.proyectotfg_julianlozano.proyectotfg.Adaptador;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.proyectotfg_julianlozano.R;
import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Categoria;
import com.example.proyectotfg_julianlozano.proyectotfg.ListaComidasActivity;

import java.util.ArrayList;

public class CategoriaAdap extends RecyclerView.Adapter<CategoriaAdap.viewholder> {
    ArrayList<Categoria> items;
    Context context;

    public CategoriaAdap(ArrayList<Categoria> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public CategoriaAdap.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context= parent.getContext();
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_categorias,parent,false);
        return new viewholder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoriaAdap.viewholder holder, int position) {

        Categoria categoria = items.get(position);

        holder.tituloTxt.setText(categoria.getNombre());

        holder.pic.setBackgroundResource(R.drawable.cat_0_background);

        int drawableResourceId = context.getResources().getIdentifier(
                categoria.getImagenC(), "drawable", context.getPackageName());

        Glide.with(context)
                .load(drawableResourceId)
                .into(holder.pic);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ListaComidasActivity.class);
                intent.putExtra("IdCategoria", items.get(position).getId());
                intent.putExtra("CatNombre", items.get(position).getNombre());
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {
        TextView tituloTxt;
        ImageView pic;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            tituloTxt=itemView.findViewById(R.id.catNombreTxt);
            pic=itemView.findViewById(R.id.imgCat);
        }
    }
}
