package com.example.mylist;

import android.os.Bundle;
import java.util.ArrayList;
import androidx.activity.EdgeToEdge;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ListView lv;
        lv = findViewById(R.id.listOfItems);
        ArrayList<String> arr = new ArrayList<>();
        arr.add("item 1");
        arr.add("item 2");
        arr.add("item 3");
        arr.add("item 4");
        arr.add("item 5");
        arr.add("item 1");
        arr.add("item 2");
        arr.add("item 3");


        ArrayAdapter<String> listAdapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, android.R.id.text1, arr);
        lv.setAdapter(listAdapter);
    }
}