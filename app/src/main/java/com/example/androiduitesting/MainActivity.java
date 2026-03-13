package com.example.androiduitesting;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    EditText editTextName;
    Button buttonAdd, buttonConfirm, buttonClear;
    ArrayList<String> dataList = new ArrayList<>();
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        editTextName = findViewById(R.id.editText_name);
        buttonAdd = findViewById(R.id.button_add);
        buttonConfirm = findViewById(R.id.button_confirm);
        buttonClear = findViewById(R.id.button_clear);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, dataList);
        cityList.setAdapter(adapter);

        buttonAdd.setOnClickListener(v -> {
            editTextName.setVisibility(android.view.View.VISIBLE);
            buttonConfirm.setVisibility(android.view.View.VISIBLE);
        });

        buttonConfirm.setOnClickListener(v -> {
            String name = editTextName.getText().toString();
            if (!name.isEmpty()) {
                dataList.add(name);
                adapter.notifyDataSetChanged();
                editTextName.setText("");
            }
        });

        buttonClear.setOnClickListener(v -> {
            dataList.clear();
            adapter.notifyDataSetChanged();
        });

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            String cityName = dataList.get(position);
            Intent intent = new Intent(MainActivity.this, ShowActivity.class);
            intent.putExtra(ShowActivity.EXTRA_CITY_NAME, cityName);
            startActivity(intent);
        });
    }
}