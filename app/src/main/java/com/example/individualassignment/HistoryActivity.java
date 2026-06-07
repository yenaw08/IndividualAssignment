package com.example.individualassignment;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    ListView listView;

    Database db;

    ArrayList<String> data;
    ArrayList<String> ids;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        listView = findViewById(R.id.listView);

        db = new Database(this);

        data = new ArrayList<>();
        ids = new ArrayList<>();

        Cursor cursor =
                db.getAllData();

        while(cursor.moveToNext()){

            ids.add(
                    cursor.getString(0));

            String month =
                    cursor.getString(1);

            double finalCost =
                    cursor.getDouble(5);

            data.add(
                    month +
                            " - RM " +
                            String.format("%.2f",
                                    finalCost));
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_list_item_1,
                        data);

        listView.setAdapter(adapter);

        listView.setOnItemClickListener(
                (parent, view, position, id) -> {

                    Intent intent =
                            new Intent(
                                    HistoryActivity.this,
                                    DetailActivity.class);

                    intent.putExtra(
                            "id",
                            ids.get(position));

                    startActivity(intent);

                });

    }
}