package com.example.goldzakatcalculator;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextInputEditText etWeight, etPrice;
    private RadioGroup rgType;
    private RadioButton rbKeep;
    private TextView tvTotalValue, tvPayableValue, tvTotalZakat;

    private final String GITHUB_URL = "https://github.com/Farawms/goldzakat";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("GoldZakatCalculator");
        }

        etWeight = findViewById(R.id.etWeight);
        etPrice = findViewById(R.id.etPrice);
        rgType = findViewById(R.id.rgType);
        rbKeep = findViewById(R.id.rbKeep);
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayableValue = findViewById(R.id.tvPayableValue);
        tvTotalZakat = findViewById(R.id.tvTotalZakat);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                kiraZakat();
            }
        });
    }

    private void kiraZakat() {
        String weightStr = etWeight.getText().toString().trim();
        String priceStr = etPrice.getText().toString().trim();

        if (weightStr.isEmpty()) {
            etWeight.setError("Please enter gold weight");
            return;
        }
        if (priceStr.isEmpty()) {
            etPrice.setError("Please enter current gold price");
            return;
        }

        double weight = Double.parseDouble(weightStr);
        double price = Double.parseDouble(priceStr);

        double x = rbKeep.isChecked() ? 85.0 : 200.0;

        double totalValue = weight * price;
        double weightMinusX = weight - x;

        if (weightMinusX < 0) {
            weightMinusX = 0;
        }

        double payableValue = weightMinusX * price;
        double totalZakat = payableValue * 0.025;

        tvTotalValue.setText(String.format(Locale.getDefault(), "Total Value of Gold: RM %.2f", totalValue));

        tvPayableValue.setVisibility(View.VISIBLE);
        tvPayableValue.setText(String.format(Locale.getDefault(), "Zakat Payable Gold Value: RM %.2f", payableValue));

        tvTotalZakat.setVisibility(View.VISIBLE);
        tvTotalZakat.setText(String.format(Locale.getDefault(), "Total Zakat: RM %.2f", totalZakat));

        Toast.makeText(this, "Calculation Completed!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_share) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Check out this Gold Zakat Calculator app!\nGitHub: " + GITHUB_URL);
            startActivity(Intent.createChooser(shareIntent, "Share via"));
            return true;
        } else if (id == R.id.action_about) {
            Intent intent = new Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}