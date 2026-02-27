package com.example.weatherforecast;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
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

import java.time.LocalDate;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    private Button showForecast;
    private Map<Integer, String> cities = new HashMap<>();
    private Map<Integer, String> periods = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initMaps();

        showForecast = (Button)findViewById(R.id.ShowForecast);
        RadioGroup groupCities = findViewById(R.id.GroupCities);
        RadioGroup groupPeriods = findViewById(R.id.GroupPeriods);

        showForecast.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedIdCity = groupCities.getCheckedRadioButtonId();
                int selectedIdPeriod = groupPeriods.getCheckedRadioButtonId();

                String cityPart;
                String periodPart;
                String urlForecast;

                if (selectedIdCity != -1 && selectedIdPeriod != -1) {
                    cityPart = cities.get(selectedIdCity);
                    periodPart = periods.get(selectedIdPeriod);
                    //Toast.makeText(getApplicationContext(), cityPart + periodPart, Toast.LENGTH_LONG).show();
                    urlForecast = "https://pogoda.mail.ru/prognoz/" + cityPart + periodPart;

                    PackageManager manager = getPackageManager();
                    Intent chromeIntent = manager.getLaunchIntentForPackage("com.android.chrome");
                    if (chromeIntent != null) {
                        Intent forecastIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(urlForecast));
                        forecastIntent.setPackage("com.android.chrome");
                        startActivity(forecastIntent);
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
    private void initMaps() {
        cities.put(R.id.Moscow, "moskva/");
        cities.put(R.id.NizhnyNovgorod, "nizhniy_novgorod/");
        cities.put(R.id.Kazan, "kazan/");
        cities.put(R.id.Novosibirsk, "novosibirsk/");
        cities.put(R.id.SaintPetersburg, "sankt_peterburg/");
        cities.put(R.id.Vladivostok, "vladivostok/");

        periods.put(R.id.Today, "");
        periods.put(R.id.Days10, "extended/");
        periods.put(R.id.Year, "by-month/");

        Calendar calendar = Calendar.getInstance();
        int monthNumber = calendar.get(Calendar.MONTH) + 1;
        String[] monthStrings = {
                "january", "february", "march", "april", "may", "june",
                "july", "august", "september", "october", "november", "december"
        };
        String monthString = monthStrings[calendar.get(Calendar.MONTH)];
        int year = calendar.get(Calendar.YEAR);

        String month = monthString + "-" + year + "/";
        periods.put(R.id.Month, month);
    }
}