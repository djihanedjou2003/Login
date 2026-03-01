package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Welcome extends AppCompatActivity {
    Button logout,calc;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.welcome);
        logout=findViewById(R.id.logout);
        calc=findViewById(R.id.calc);
    }
    public void logout(View v){
        Intent intent= new Intent(this, MainActivity.class);
        startActivity(intent);
    }
    public void calculator(View v){
        Intent intent= new Intent(this, Calculator.class);
        startActivity(intent);
    }


}
