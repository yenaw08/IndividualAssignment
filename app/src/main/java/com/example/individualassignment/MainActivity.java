package com.example.individualassignment;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spMonth;
    EditText etUnit;
    SeekBar seekRebate;
    TextView tvRebate, tvTotal, tvFinal;

    Button btnCalculate;
    Button btnHistory;
    Button btnAbout;

    Database db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spMonth = findViewById(R.id.spMonth);
        etUnit = findViewById(R.id.etUnit);
        seekRebate = findViewById(R.id.seekRebate);

        tvRebate = findViewById(R.id.tvRebate);
        tvTotal = findViewById(R.id.tvTotal);
        tvFinal = findViewById(R.id.tvFinal);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnHistory = findViewById(R.id.btnHistory);
        btnAbout = findViewById(R.id.btnAbout);

        db = new Database(this);

        String[] months = {
                "January",
                "February",
                "March",
                "April",
                "May",
                "June",
                "July",
                "August",
                "September",
                "October",
                "November",
                "December"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        months);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spMonth.setAdapter(adapter);

        seekRebate.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        tvRebate.setText(progress + "%");
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                });

        btnCalculate.setOnClickListener(v -> {

            String unitText =
                    etUnit.getText().toString();

            if(unitText.isEmpty()){

                etUnit.setError("Enter unit");
                return;
            }

            int unit =
                    Integer.parseInt(unitText);

            if(unit < 1 || unit > 1000){

                etUnit.setError(
                        "Unit must be between 1 and 1000");
                return;
            }

            String month =
                    spMonth.getSelectedItem().toString();

            int rebate =
                    seekRebate.getProgress();

            double total =
                    calculateCharge(unit);

            double finalCost =
                    total - (total * rebate / 100.0);

            tvTotal.setText(
                    String.format(
                            "Total Charges : RM %.2f",
                            total));

            tvFinal.setText(
                    String.format(
                            "Final Cost : RM %.2f",
                            finalCost));

            boolean insert =
                    db.insertData(
                            month,
                            unit,
                            rebate,
                            total,
                            finalCost);

            if(insert){

                Toast.makeText(
                        MainActivity.this,
                        "Calculation completed and saved successfully",
                        Toast.LENGTH_SHORT).show();
            }

        });

        btnHistory.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            HistoryActivity.class);

            startActivity(intent);

        });

        btnAbout.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            AboutActivity.class);

            startActivity(intent);

        });

    }

    private double calculateCharge(int unit){

        double total = 0;

        if(unit <= 200){

            total = unit * 0.218;
        }

        else if(unit <= 300){

            total =
                    (200 * 0.218)
                            +
                            ((unit - 200) * 0.334);
        }

        else if(unit <= 600){

            total =
                    (200 * 0.218)
                            +
                            (100 * 0.334)
                            +
                            ((unit - 300) * 0.516);
        }

        else{

            total =
                    (200 * 0.218)
                            +
                            (100 * 0.334)
                            +
                            (300 * 0.516)
                            +
                            ((unit - 600) * 0.546);
        }

        return total;
    }

}