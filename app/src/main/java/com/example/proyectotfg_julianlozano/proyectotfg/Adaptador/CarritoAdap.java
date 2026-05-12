package com.example.proyectotfg_julianlozano.proyectotfg.Adaptador;

import android.content.Context;
import android.view.LayoutInflater;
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
import com.example.proyectotfg_julianlozano.proyectotfg.Helper.ChangeNumberItemsListener;
import com.example.proyectotfg_julianlozano.proyectotfg.Helper.ManagmentCart;
import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Comidas;

import java.util.ArrayList;

public class CarritoAdap extends RecyclerView.Adapter<CarritoAdap.viewholder> {
    ArrayList<Comidas> lista;
    private ManagmentCart managmentCart;
    ChangeNumberItemsListener changeNumberItemsListener;

    public CarritoAdap(ArrayList<Comidas> lista, Context context, ChangeNumberItemsListener changeNumberItemsListener) {
        this.lista = lista;
        managmentCart = new ManagmentCart(context);
        this.changeNumberItemsListener = changeNumberItemsListener;
    }

    @NonNull
    @Override
    public CarritoAdap.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.viewholder_carrito, parent, false);
        return new viewholder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull CarritoAdap.viewholder holder, int position) {
        holder.tituloTxt.setText(lista.get(position).getTitulo());
        holder.precioProd.setText("$"+(lista.get(position).getNumeroDeProd()*lista.get(position).getPrecio()));
        holder.totalPorProduc.setText(lista.get(position).getNumeroDeProd()+" * $"+(lista.get(position).getPrecio()));
        holder.num.setText(lista.get(position).getNumeroDeProd()+"");

        Glide.with(holder.itemView.getContext())
                .load(lista.get(position).getImagen())
                .transform(new CenterCrop(), new RoundedCorners(30))
                .into(holder.imagen);

        holder.masCarritoBoton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                managmentCart.plusNumberItem(lista, position, new ChangeNumberItemsListener() {
                    @Override
                    public void change(){
                        notifyDataSetChanged();
                        changeNumberItemsListener.change();
                    }
                });
            }
        });

        holder.menosCarritoBoton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                managmentCart.minusNumberItem(lista, position, new ChangeNumberItemsListener() {
                    @Override
                    public void change(){
                        notifyDataSetChanged();
                        changeNumberItemsListener.change();
                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
        TextView tituloTxt, totalPorProduc, precioProd, numeroProdTxt, menosCarritoBoton, masCarritoBoton, num;
        ImageView imagen;
        public viewholder(@NonNull View itemView) {
            super(itemView);

            tituloTxt = itemView.findViewById(R.id.tituloTxt);
            totalPorProduc = itemView.findViewById(R.id.totalPorProduc);
            precioProd = itemView.findViewById(R.id.precioProd);
            numeroProdTxt = itemView.findViewById(R.id.numeroProdTxt);
            menosCarritoBoton = itemView.findViewById(R.id.menosCarritoBoton);
            masCarritoBoton = itemView.findViewById(R.id.masCarritoBoton);
            imagen = itemView.findViewById(R.id.imagen);
            num = itemView.findViewById(R.id.numeroProdTxt);
        }
    }
}
