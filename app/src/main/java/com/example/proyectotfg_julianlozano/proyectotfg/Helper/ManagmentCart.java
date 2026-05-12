package com.example.proyectotfg_julianlozano.proyectotfg.Helper;

import android.content.Context;
import android.widget.Toast;

import com.example.proyectotfg_julianlozano.proyectotfg.servidorComida.Comidas;

import java.util.ArrayList;


public class ManagmentCart {
    private Context context;
    private TinyDB tinyDB;

    public ManagmentCart(Context context) {
        this.context = context;
        this.tinyDB=new TinyDB(context);
    }

    public void insertFood(Comidas item) {
        ArrayList<Comidas> listpop = getListCart();
        boolean existAlready = false;
        int n = 0;
        for (int i = 0; i < listpop.size(); i++) {
            if (listpop.get(i).getTitulo().equals(item.getTitulo())) {
                existAlready = true;
                n = i;
                break;
            }
        }
        if(existAlready){
            listpop.get(n).setNumeroDeProd(item.getNumeroDeProd());
        }else{
            listpop.add(item);
        }
        tinyDB.putListObject("CartList",listpop);
        Toast.makeText(context, "Added to your Cart", Toast.LENGTH_SHORT).show();
    }

    public ArrayList<Comidas> getListCart() {
        return tinyDB.getListObject("CartList");
    }

    public Double getTotalFee(){
        ArrayList<Comidas> listItem=getListCart();
        double fee=0;
        for (int i = 0; i < listItem.size(); i++) {
            fee=fee+(listItem.get(i).getPrecio()*listItem.get(i).getNumeroDeProd());
        }
        return fee;
    }
    public void minusNumberItem(ArrayList<Comidas> listItem,int position,ChangeNumberItemsListener changeNumberItemsListener){
        if(listItem.get(position).getNumeroDeProd()==1){
            listItem.remove(position);
        }else{
            listItem.get(position).setNumeroDeProd(listItem.get(position).getNumeroDeProd()-1);
        }
        tinyDB.putListObject("CartList",listItem);
        changeNumberItemsListener.change();
    }
    public  void plusNumberItem(ArrayList<Comidas> listItem,int position,ChangeNumberItemsListener changeNumberItemsListener){
        listItem.get(position).setNumeroDeProd(listItem.get(position).getNumeroDeProd()+1);
        tinyDB.putListObject("CartList",listItem);
        changeNumberItemsListener.change();
    }
}
