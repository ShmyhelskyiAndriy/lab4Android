package com.ldubgd.labs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class FourthActivity extends AppCompatActivity {

    Button firstInterface;
    Button secondInterface;
    Button thirdInterface;
    Button fifthInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fourth_interface);

        firstInterface = findViewById(R.id.firstInterface);
        secondInterface = findViewById(R.id.secondInterface);
        thirdInterface = findViewById(R.id.thirdInterface);
        fifthInterface = findViewById(R.id.fifthInterface);

        firstInterface.setOnClickListener(v ->
                startActivity(new Intent(FourthActivity.this, MainActivity.class)));

        secondInterface.setOnClickListener(v ->
                startActivity(new Intent(FourthActivity.this, SecondActivity.class)));

        thirdInterface.setOnClickListener(v ->
                startActivity(new Intent(FourthActivity.this, ThirdActivity.class)));

        fifthInterface.setOnClickListener(v ->
                startActivity(new Intent(FourthActivity.this, FifthActivity.class)));
    }
}
