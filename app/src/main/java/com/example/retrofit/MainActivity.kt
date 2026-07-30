package com.example.retrofit

import android.os.Bundle
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val viewModel: WeatherItemViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonToday: Button = findViewById(R.id.buttonToday)
        val buttonTomorrow: Button = findViewById(R.id.buttonTomorrow)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, FragmentInitial())
                .commit()
        }

        viewModel.getForecast(
            "Pietermaritzburg",
            "metric"
        )

        buttonToday.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.fragmentContainer,
                    FragmentWeatherToday()
                )
                .commit()
        }

        buttonTomorrow.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(
                    R.id.fragmentContainer,
                    FragmentWeatherTomorrow()
                )
                .commit()
        }
    }
}