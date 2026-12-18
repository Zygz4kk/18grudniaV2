package com.example.a18grudniav2;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    ListView listViewObowiazki;
    ArrayList<String> Obowiazki;
    ArrayAdapter<String> arrayAdapterObowiazki;
    EditText editTextObowiazki;
    Button buttonDodaj;
    EditText editSubText;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Obowiazki = new ArrayList<>();
        Obowiazki.add("Zadanie");
        Obowiazki.add("Sprawdzian");
        Obowiazki.add("Posprzątać pokój");
        arrayAdapterObowiazki = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, Obowiazki);
        listViewObowiazki = findViewById(R.id.lista);
        editTextObowiazki = findViewById(R.id.editTextText);
        editSubText = findViewById(R.id.editTextText2);
        buttonDodaj = findViewById(R.id.button);
        listViewObowiazki.setAdapter(arrayAdapterObowiazki);
        buttonDodaj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        String obowiazek = editTextObowiazki.getText().toString();
                        String opis = editSubText.getText().toString();
                        HashMap<String, String> zadanie = new HashMap<>();
                        zadanie.put("tytul", obowiazek);
                        zadanie.put("opis", opis);
                        Obowiazki.add(obowiazek + "\n" + opis);
                        arrayAdapterObowiazki.notifyDataSetChanged();
                    }
                }
        );
    }
}