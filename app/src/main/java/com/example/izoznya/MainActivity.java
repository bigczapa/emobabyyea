package com.example.izoznya;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


    }

    public void witaj(View view) {
        view.setBackgroundColor(Color.RED);
        Toast.makeText(this, "emo baby yea", Toast.LENGTH_SHORT).show();

    }
}