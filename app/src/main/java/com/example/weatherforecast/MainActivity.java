package com.example.weatherforecast;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private Button showForecast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        showForecast = (Button)findViewById(R.id.ShowForecast);
        RadioGroup groupCities = findViewById(R.id.GroupCities);
        RadioGroup groupPeriods = findViewById(R.id.GroupPeriods);

        showForecast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedIdCity = groupCities.getCheckedRadioButtonId();
                int selectedIdPeriod = groupPeriods.getCheckedRadioButtonId();

                if (selectedIdCity != -1 && selectedIdPeriod != -1) {
                    PackageManager manager = getPackageManager();
                    Intent chromeIntent = manager.getLaunchIntentForPackage("com.android.chrome");
                    if (chromeIntent != null) {
                        startActivity(chromeIntent);
                    } else {
                        Toast.makeText(getApplicationContext(), "Cannot open app", Toast.LENGTH_LONG).show();
                    }
                }
                else {
                    Toast.makeText(getApplicationContext(), "Choose both options", Toast.LENGTH_LONG).show();
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}