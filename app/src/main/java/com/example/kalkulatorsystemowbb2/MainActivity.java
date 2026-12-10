package com.example.kalkulatorsystemowbb2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    Button button0, button1,button2,button3,button4,button5,button6,button7,button8,button9,button10,button11,button12,button13,button14,button15, buttonPolicz, buttonWyczysc;
    Spinner spinnerZ, spinnerNa;
    TextView textViewWynik, textViewLiczba;
    int wybranySystemNa = 2;
    int wybranySystemZ = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button0 = findViewById(R.id.button0);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);
        button10 = findViewById(R.id.button10);
        button11 = findViewById(R.id.button11);
        button12 = findViewById(R.id.button12);
        button13 = findViewById(R.id.button13);
        button14 = findViewById(R.id.button14);
        button15 = findViewById(R.id.button15);

        buttonPolicz = findViewById(R.id.buttonPolicz);
        buttonWyczysc = findViewById(R.id.buttonWyczysc);

        spinnerZ = findViewById(R.id.spinnerZ);
        spinnerNa = findViewById(R.id.spinnerNa);

        textViewWynik = findViewById(R.id.textViewWynik);
        textViewLiczba = findViewById(R.id.textViewLiczba);

        ArrayList<Button> listaButtow = new ArrayList<>();
        listaButtow.add(button0);
        listaButtow.add(button1);
        listaButtow.add(button2);
        listaButtow.add(button3);
        listaButtow.add(button4);
        listaButtow.add(button5);
        listaButtow.add(button6);
        listaButtow.add(button7);
        listaButtow.add(button8);
        listaButtow.add(button9);
        listaButtow.add(button10);
        listaButtow.add(button11);
        listaButtow.add(button12);
        listaButtow.add(button13);
        listaButtow.add(button14);
        listaButtow.add(button15);


        spinnerZ.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        textViewWynik.setText("wybrano: "+i);
                        wybranySystemZ = i+2;
                        for(int j=0; j<=i+1; j++){
                            listaButtow.get(j).setEnabled(true);
                        }
                        for(int j = i+2; j<16; j++){
                            listaButtow.get(j).setEnabled(false);
                        }
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                }
        );
        spinnerNa.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                        wybranySystemNa = i+2;
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> adapterView) {

                    }
                }
        );

        for (Button button:listaButtow) {
            button.setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            String liczba = button.getText().toString();
                            String juzWpisane = textViewLiczba.getText().toString();
                            if(juzWpisane.charAt(0)=='0'){
                                String juzWpisane2 = juzWpisane;
                                juzWpisane = "";
                                for (int i=1; i<juzWpisane.length(); i++){
                                    juzWpisane += juzWpisane2.charAt(i);
                                }
                            }
                            textViewLiczba.setText(juzWpisane+liczba+"");
                        }
                    }
            );

            buttonPolicz.setOnClickListener(
                    new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            String liczba1 = textViewLiczba.getText().toString();
                            if(wybranySystemNa==10){
                                Kalkulator kalkulator = new Kalkulator();
                                textViewWynik.setText(kalkulator.przeliczNaSystemDziesietny(liczba1, wybranySystemZ)+"");
                            }else{
                                Kalkulator kalkulator = new Kalkulator();
                                int liczba2 = 0;
                                liczba2 = kalkulator.przeliczNaSystemDziesietny(liczba1, wybranySystemZ);
                                textViewWynik.setText(kalkulator.przeliczZSystemuDzisietnego(liczba2, wybranySystemNa)+"");
                            }
                        }
                    }
            );
        }
    }
}