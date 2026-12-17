package com.example.list_opertations;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Spinner spinner;

    AutoCompleteTextView autocomp;

    ArrayList<String> countries = new ArrayList<>();

    ArrayList<String> lang = new ArrayList<>();

//    String[] name = {"utkarsh", "vishnu", "jash", "aban", "aditya",
//            "pranva", "huazifa", "meghna", "bhoomi", "krishna",
//            "shubham", "sanskar", "abhishek", "saniya", "neel",
//            "red", "darsh", "arshiya", "bhavana", "harsh", "unati", "jhonny", "kela", "mohit", "sneha", "neha", "darshan", "rahul", "janki",
//            "vihang"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.lv);
        spinner = findViewById(R.id.spin);
        autocomp = findViewById(R.id.atcmp);

        countries.add("India");
        countries.add("Canada");
        countries.add("USA");
        countries.add("Germany");
        countries.add("Russia");
        countries.add("Australia");
        countries.add("Sweden");

        lang.add("gujarati");
        lang.add("marathi");
        lang.add("hindi");
        lang.add("sanskrit");
        lang.add("telgu");

//        LIST VIEW

//        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, name);
//       listView.setAdapter(adapter);
//
//       listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//           @Override
//           public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
//               if(position == 0){
//                   Toast.makeText(MainActivity.this,"Clicked first element", Toast.LENGTH_SHORT).show();
//               }
//           });
//       }

//        SPINNER

        ArrayAdapter<String> adapter1 = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, countries);
        spinner.setAdapter(adapter1);



//        AUTO COMPLETE

        ArrayAdapter<String> adapter2 = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lang);
        autocomp.setAdapter(adapter2);
        autocomp.setThreshold(2);



}
}


