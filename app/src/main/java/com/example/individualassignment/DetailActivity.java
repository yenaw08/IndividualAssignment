package com.example.individualassignment;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    EditText etMonth;
    EditText etUnit;
    EditText etRebate;
    EditText etTotal;
    EditText etFinal;

    Button btnUpdate;
    Button btnDelete;

    Database db;

    String recordId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        etMonth = findViewById(R.id.etMonth);
        etUnit = findViewById(R.id.etUnit);
        etRebate = findViewById(R.id.etRebate);
        etTotal = findViewById(R.id.etTotal);
        etFinal = findViewById(R.id.etFinal);

        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        db = new Database(this);

        recordId = getIntent().getStringExtra("id");

        Cursor cursor = db.getOneData(recordId);

        if (cursor.moveToFirst()) {

            etMonth.setText(cursor.getString(1));

            etUnit.setText(
                    String.valueOf(cursor.getInt(2)));

            etRebate.setText(
                    String.valueOf(cursor.getInt(3)));

            etTotal.setText(
                    String.format("%.2f", cursor.getDouble(4)));

            etFinal.setText(
                    String.format("%.2f", cursor.getDouble(5)));
        }

        btnUpdate.setOnClickListener(v -> {

            try {

                boolean result = db.updateData(
                        recordId,
                        etMonth.getText().toString(),
                        Integer.parseInt(
                                etUnit.getText().toString()),
                        Integer.parseInt(
                                etRebate.getText().toString()),
                        Double.parseDouble(
                                etTotal.getText().toString()),
                        Double.parseDouble(
                                etFinal.getText().toString())
                );

                if (result) {

                    Toast.makeText(
                            DetailActivity.this,
                            "Updated Successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    Toast.makeText(
                            DetailActivity.this,
                            "Update Failed",
                            Toast.LENGTH_SHORT
                    ).show();
                }

            } catch (Exception e) {

                Toast.makeText(
                        DetailActivity.this,
                        "Please enter valid data",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });

        btnDelete.setOnClickListener(v -> {

            boolean result =
                    db.deleteData(recordId);

            if (result) {

                Toast.makeText(
                        DetailActivity.this,
                        "Deleted Successfully",
                        Toast.LENGTH_SHORT
                ).show();

                finish();

            } else {

                Toast.makeText(
                        DetailActivity.this,
                        "Delete Failed",
                        Toast.LENGTH_SHORT
                ).show();
            }

        });

    }
}