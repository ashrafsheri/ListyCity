package com.example.listcity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {
    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;

    EditText etCity;
    Button btnAdd, btnDelete;

    int selectedIndex = -1; // stores which city is selected

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        etCity = findViewById(R.id.et_city);
        btnAdd = findViewById(R.id.btn_add);
        btnDelete = findViewById(R.id.btn_delete);

        String[] cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin",
                "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};

        dataList = new ArrayList<>(Arrays.asList(cities));

        // built-in layout that supports selection highlight
        cityAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_activated_1,
                dataList);

        cityList.setAdapter(cityAdapter);

        // When user taps a city, remember it
        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
            cityList.setItemChecked(position, true);
        });

        // ADD button
        btnAdd.setOnClickListener(v -> {
            String newCity = etCity.getText().toString().trim();

            if (newCity.isEmpty()) {
                Toast.makeText(this, "Enter a city name first", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.add(newCity);
            cityAdapter.notifyDataSetChanged();
            etCity.setText("");
        });

        // DELETE button (delete selected)
        btnDelete.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Select a city to delete", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selectedIndex);
            cityAdapter.notifyDataSetChanged();

            // clear selection
            cityList.clearChoices();
            selectedIndex = -1;
        });
    }
}