package com.example.proyectotfg_julianlozano.proyectotfg;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.proyectotfg_julianlozano.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;


public class DataBaseActivity extends AppCompatActivity {

    FirebaseAuth Mauth;
    protected FirebaseDatabase database;
    public String TAG = "APPETITO";
    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        database = FirebaseDatabase.getInstance();
        Mauth = FirebaseAuth.getInstance();

    }
}
