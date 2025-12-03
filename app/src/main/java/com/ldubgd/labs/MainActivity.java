package com.ldubgd.labs;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button secondInterface;
    Button thirdInterface;
    Button fourthInterface;
    Button fifthInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        secondInterface = findViewById(R.id.secondInterface);
        thirdInterface = findViewById(R.id.thirdInterface);
        fourthInterface = findViewById(R.id.fourthInterface);
        fifthInterface = findViewById(R.id.fifthInterface);

        secondInterface.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SecondActivity.class)));

        thirdInterface.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ThirdActivity.class)));

        fourthInterface.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FourthActivity.class)));

        fifthInterface.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, FifthActivity.class)));
    }
}
