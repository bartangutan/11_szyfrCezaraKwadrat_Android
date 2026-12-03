package com.example.szyfrycezarakwadratbb;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editTextText;
    RadioGroup radioGroup1;
    Button buttonSzyfruj;
    TextView textViewWynik;
    RadioButton radioButtonKwadrat, radioButtonCezar;
    String szyfr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editTextText = findViewById(R.id.editTextText);
        radioGroup1 = findViewById(R.id.radioGoup1);
        buttonSzyfruj = findViewById(R.id.buttonSzyfruj);
        textViewWynik = findViewById(R.id.textViewWynik);
        radioButtonKwadrat = findViewById(R.id.radioButtonKwadrat);
        radioButtonCezar = findViewById(R.id.radioButtonCezar);
        radioGroup1.setOnCheckedChangeListener(
                new RadioGroup.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(@NonNull RadioGroup radioGroup, int i) {
                        RadioButton rad1 = findViewById(i);
                        szyfr = rad1.getText().toString();
                    }
                }
        );


        buttonSzyfruj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        if(szyfr.equals("kwadrat")){
                            textViewWynik.setText("Zaszyfrowany tekst: "+ szyfrujKwadratem(editTextText.getText().toString()));
                        }
                        if(szyfr.equals("cezar")){
                            textViewWynik.setText("cezaaar");
                        }

                    }
                }
        );

    }
    public static String szyfrujKwadratem(String slowoDoZaszyfrowania) {
        //indexami. jak kwadrat 16 to indeksami skaczemy co 4
        //jeśli nasz string nie jest równy 16 to pod jego koniec dodać "_" żeby wyrównać
        int dlugosc = slowoDoZaszyfrowania.length();
        int scianaKwadratu = 1;
        int poleKwadratu = 1;
        while(dlugosc>poleKwadratu){
            scianaKwadratu++;
            poleKwadratu = scianaKwadratu*scianaKwadratu;
        }
        int ileDopisac = poleKwadratu-dlugosc;
        for(int i = 0; i<ileDopisac; i++){
            slowoDoZaszyfrowania+="_";
        }
        String zaszyfrowaneSlowo = "";
        for(int i = 0; i<scianaKwadratu; i++){
            for(int j = 0; j<scianaKwadratu; j++){
                zaszyfrowaneSlowo+=slowoDoZaszyfrowania.charAt(i+(j*scianaKwadratu));
            }
        }

        return zaszyfrowaneSlowo;
    }
}