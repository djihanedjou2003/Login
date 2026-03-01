package com.example.login;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    Button login;
    TextView wait;
    EditText password,username;
    Activity main1,main2;
    int x=0;
    String name=null,pass=null;
    Toast t;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        login=findViewById(R.id.login);
        password=findViewById(R.id.password);
        username=findViewById(R.id.username);
        wait=findViewById(R.id.wait);
    }
    public void testvalidity(View v){
        if(t!=null){
            t.cancel();
        }
        name=username.getText().toString();
        pass=password.getText().toString();
        if(!name.equals("")&&!pass.equals("")){
                if(x<5){
                    if(name.equals("djihane")&&pass.equals("djihane")){
                        t= Toast.makeText(MainActivity.this,"login successfull",Toast.LENGTH_SHORT);
                        t.show();
                        openactivity2();
                    }else{
                        t= Toast.makeText(MainActivity.this,"login failed try again",Toast.LENGTH_SHORT);
                        t.show();
                    }
                        x=x+1;
                }else{
                   wait.setText("you are blocked please wait 10s");
                   wait.setVisibility(View.VISIBLE);
                    new CountDownTimer(10000,1000){
                        @Override
                        public void onTick(long millisUntilFinished) {
                            if(t!=null){
                                t.cancel();
                            }

                            login.setBackgroundColor(Color.parseColor("#7c8083"));
                            login.setEnabled(false);
                            wait.setText("please wait,time left "+millisUntilFinished/1000+"s");
                        }
                        @Override
                        public void onFinish() {
                            wait.setVisibility(View.INVISIBLE);
                            try {
                                Thread.sleep(500);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            t= Toast.makeText(MainActivity.this,"you can try to login now",Toast.LENGTH_SHORT);
                            t.show();
                            login.setEnabled(true);
                            login.setBackgroundColor(Color.parseColor("#ffffff"));
                            x=0;
                        }
                    }.start();
//                    t= Toast.makeText(MainActivity.this,"you are blocked please wait 10s",Toast.LENGTH_SHORT);
//                    t.show();
//                    new CountDownTimer(10000,1000){
//                        @Override
//                        public void onTick(long millisUntilFinished) {
//                            if(t!=null){
//                                t.cancel();
//                            }
//                            login.setEnabled(false);
//                            t=Toast.makeText(MainActivity.this,"wait "+millisUntilFinished/1000+"s",Toast.LENGTH_SHORT);
//                            t.show();
//                        }
//                        @Override
//                        public void onFinish() {
//                            t= Toast.makeText(MainActivity.this,"you can try to login now",Toast.LENGTH_SHORT);
//                            t.show();
//                            login.setEnabled(true);
//                            x=0;
//                        }
//                    }.start();
                }
        }else{
            if(name.equals("")&&pass.equals("")){
                Toast.makeText(MainActivity.this,"enter the username and the password",Toast.LENGTH_SHORT).show();
            }else {
                if (name.equals("")) {
                    Toast.makeText(MainActivity.this, "enter the username", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "enter the password", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }
    public void openactivity2(){
    Intent intent= new Intent(this, Welcome.class);
    startActivity(intent);
    }
}