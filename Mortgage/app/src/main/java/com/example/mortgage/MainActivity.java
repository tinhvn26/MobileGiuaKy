package com.example.mortgage;

import android.content.Intent;
import android.os.Bundle;
import android.text.style.TtsSpan;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    public static Mortgage mortgage;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mortgage = new Mortgage(this);
        setContentView(R.layout.activity_main);
    }
    protected void onStart(){
        super.onStart();
        updateView();
    }
    public void modifyData(View data){
        Intent intent = new Intent(this, DataActivity.class);
        this.startActivity(intent);
        overridePendingTransition(R.anim.slide_from_left, 0);
    }
    public void updateView(){
        TextView amountTV = findViewById(R.id.amount);
        amountTV.setText(mortgage.getFormattedAmount());

        TextView yearsTV = findViewById(R.id.years);
        yearsTV.setText(String.valueOf(mortgage.getYears()));

        TextView rateTV = findViewById(R.id.rate);
        rateTV.setText(String.format(Locale.US, "%.2f%%", 100 * mortgage.getRate()));

        TextView monthlyTV = findViewById(R.id.payment);
        monthlyTV.setText(mortgage.formattedMonthlyPayment());

        TextView totalTV = findViewById(R.id.total);
        totalTV.setText(mortgage.fomattedTotalPayment());
    }

}