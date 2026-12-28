package com.example.tipcalculatorapp;

import android.os.Bundle;
import android.view.View;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tipcalculatorapp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    public static ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mainBinding.helpButton.setOnClickListener(this);

        mainBinding.billAmountInput.addTextChangedListener(textWatcher);
        mainBinding.tipPercentInput.addTextChangedListener(textWatcher);

        mainBinding.roundUpSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            calculateTip();
        });

        calculateTip();
    }

    @Override
    public void onClick(View view) {

        if (view.getId() == R.id.helpButton) {
            showHelp();
        }
    }

    TextWatcher textWatcher = new TextWatcher() {
        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            calculateTip();
        }

        @Override
        public void afterTextChanged(Editable s) {
        }
    };

    void calculateTip() {

        String billText = mainBinding.billAmountInput.getText().toString();
        String percentText = mainBinding.tipPercentInput.getText().toString();

        double billAmount = 0;
        double tipPercentage = 0;

        if (!billText.isEmpty()) {
            billAmount = Double.parseDouble(billText);
        }

        if (!percentText.isEmpty()) {
            tipPercentage = Double.parseDouble(percentText);
        }

        double tipAmount = billAmount * tipPercentage / 100;

        if (mainBinding.roundUpSwitch.isChecked()) {
            tipAmount = Math.ceil(tipAmount);
        }

        mainBinding.tipAmountText.setText(String.format("%.2f", tipAmount));
    }

    void showHelp() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle(R.string.help_title);
        builder.setMessage(R.string.help_message);
        builder.setPositiveButton(R.string.ok, null);
        builder.show();
    }
}
