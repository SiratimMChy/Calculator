package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {
    private EditText edit;
    int cnt=0,temp,f=0;
    double n1,n2,n3,n4;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edit = findViewById(R.id.editTextText);
        edit.setShowSoftInputOnFocus(false);


    }

    public void Number(View v) {
        if(cnt==0){
            edit.setText("");
            cnt=1;
        }
        String S1 = edit.getText().toString();

        if (v.getId()==R.id.Zero){
                S1 += "0";
        }
        else if (v.getId()==R.id.One){
            S1 += "1";
        }
        else if (v.getId()==R.id.Two){
            S1 += "2";
        }
        else if (v.getId()==R.id.Three){
            S1 += "3";
        }
        else if (v.getId()==R.id.Four){
            S1 += "4";
        }
        else if (v.getId()==R.id.Five){
            S1 += "5";
        }
        else if (v.getId()==R.id.Six){
            S1 += "6";
        }
        else if (v.getId()==R.id.Seven){
            S1 += "7";
        }
        else if (v.getId()==R.id.Eight){
            S1 += "8";
        }
        else if (v.getId()==R.id.Nine){
            S1 += "9";
        }
        else if (v.getId()==R.id.Dot){
            if(f==0){
                S1 += ".";
                f=1;
            }
        }
        else if (v.getId()==R.id.Pi){
            S1 += "3.1416";
        }

        edit.setText(S1);
    }

    public void Operation(View v) {

        if (v.getId()==R.id.AC){
            edit.setText("0");
            cnt=0;
            f=0;
        }

        if(v.getId()==R.id.Square){
            String S1 = String.valueOf(edit.getText());
            n1 = Double.parseDouble(S1);
            n2 =Math.pow(Double.parseDouble(S1),2);
            int n3;
            n3= (int) n2;

            if(n3==n2){

                edit.setText(String.format(String.valueOf(n3)));
            }
            else {
                edit.setText(String.format(String.valueOf(n2)));
            }
            f=0;
        }
        if(v.getId()==R.id.Root){
            String S1 = String.valueOf(edit.getText());
            n1 = Math.sqrt(Double.parseDouble(S1));
            int n3;
            n3= (int) n1;
            if(n1==n3){
                edit.setText(String.format(String.valueOf(n3)));
            }
            else{
                edit.setText(String.format(String.valueOf(n1)));
            }
            f=0;
        }
        if(v.getId()==R.id.plus){
            String S1 = String.valueOf(edit.getText());
            n1 = Double.parseDouble(S1);
            n3 = n1+n3;
            edit.setText("");
            temp =0;
            f=0;
        }
        if(v.getId()==R.id.Minus){
            String S1 = String.valueOf(edit.getText());
            n1 = Double.parseDouble(S1);
            if(n3==0)
            {
                n3=n1;
            }
            else
            {
                n3=n3-n1;
            }
            edit.setText("");
            temp =1;
            f=0;

        }
        if(v.getId()==R.id.Divide){
            String S1 = String.valueOf(edit.getText());
            n1 = Double.parseDouble(S1);
            if(n3==0)
            {
                n3=n1;
            }
            else
            {
                n3=n3/n1;
            }
            edit.setText("");
            temp =2;
            f=0;

        }
        if(v.getId()==R.id.MM){
            String S1 = String.valueOf(edit.getText());
            n1 = Double.parseDouble(S1);
            if(n3==0)
            {
                n3=n1;
            }
            else
            {
                n3=n3*n1;
            }
            edit.setText("");
            temp=3;
            f=0;

        }
        if(v.getId()==R.id.Equal) {
            if (temp == 0) {
                String S2 = String.valueOf(edit.getText());
                n2 = Double.parseDouble(S2);
                n4 = n3 + n2;
                int n5;
                n5=(int) n4;
                if(n5==n4)
                {
                    edit.setText(String.format(String.valueOf(n5)));
                }
                else {
                    edit.setText(String.format(String.valueOf(n4)));
                }
                n3 = 0;
                n4 = 0;
                f=1;
            }
            if (temp == 1) {
                String S2 = String.valueOf(edit.getText());
                n2 = Double.parseDouble(S2);
                n4 = n3 - n2;
                int n5;
                n5=(int) n4;
                if(n5==n4)
                {
                    edit.setText(String.format(String.valueOf(n5)));
                }
                else {
                    edit.setText(String.format(String.valueOf(n4)));
                }
                n3 = 0;
                n4 = 0;
                f=1;
            }
            if (temp == 2) {
                String S2 = String.valueOf(edit.getText());
                n2 = Double.parseDouble(S2);
                n4 = n3 / n2;
                int n5;
                n5=(int) n4;
                if(n5==n4)
                {
                    edit.setText(String.format(String.valueOf(n5)));
                }
                else {
                    edit.setText(String.format(String.valueOf(n4)));
                }
                n3 = 0;
                n4 = 0;
                f=1;


            }
            if (temp == 3) {
                String S2 = String.valueOf(edit.getText());
                n2 = Double.parseDouble(S2);
                n4 = n3 * n2;
                int n5;
                n5=(int) n4;
                if(n5==n4)
                {
                    edit.setText(String.format(String.valueOf(n5)));
                }
                else {
                    edit.setText(String.format(String.valueOf(n4)));
                }
                n3 = 0;
                n4 = 0;
                f=1;

            }
        }
    }
}