package com.example.login;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

public class Calculator extends AppCompatActivity {
    TextView result;
    EditText solution;
    HorizontalScrollView result1,result2;
    boolean s=false;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.calculator);
        result=findViewById(R.id.result);
        result1=findViewById(R.id.result1);
        result2=findViewById(R.id.result2);
        solution=findViewById(R.id.solution);
        solution.setShowSoftInputOnFocus(false);
    }
    public void setWord(View v){
        if(s==false){
            result.setText("0");
            solution.setText("");
            s=true;}
        solution.getText().replace(Math.min(solution.getSelectionStart(),solution.getSelectionEnd()), Math.max(solution.getSelectionStart(),solution.getSelectionEnd()),
                ((Button) v).getText().toString());

    }
    public void setresult(View v){
        ScriptEngineManager manager = new ScriptEngineManager();
        try {
            result.setText(String.valueOf(manager.getEngineByName("js").eval(solution.getText().toString())));
            s=false;
        } catch (ScriptException e) {
            Log.d("ERRO", e.toString());
            Toast.makeText(this,e.toString(),Toast.LENGTH_SHORT).show();
        }
    }

    public void delete(View view) {
        if(solution.getText().toString().length()>0) {
            if (solution.getSelectionStart() - solution.getSelectionEnd() != 0) {
                solution.getText().replace(Math.min(solution.getSelectionStart(), solution.getSelectionEnd()), Math.max(solution.getSelectionStart(), solution.getSelectionEnd()),
                        "");
                solution.setSelection(solution.getText().length());
            } else {
                if(solution.getSelectionStart()!=0) {
                    if (solution.getText().length() > solution.getSelectionStart()) {
                        solution.setText(solution.getText().toString().substring(0, solution.getSelectionStart() - 1) + solution.getText().toString().substring(solution.getSelectionStart(), solution.getText().length() - 1));
                        solution.setSelection(solution.getText().length());
                    } else {
                        solution.setText(solution.getText().toString().substring(0, solution.getText().length() - 1));
                        solution.setSelection(solution.getText().length());

                    }
                }
            }
        }
    }

    public void clear(View view) {
        solution.setText("0");
        result.setText("0");
        result1.setScrollBarSize(0);
        result2.setScrollBarSize(0);
        s=false;
    }

    public void logout(View view) {
        Intent intent= new Intent(this, MainActivity.class);
        startActivity(intent);
    }
}
