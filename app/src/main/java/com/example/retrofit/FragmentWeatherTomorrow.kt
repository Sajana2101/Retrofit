package com.example.retrofit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class FragmentWeatherTomorrow : Fragment() {

    private val viewModel: WeatherItemViewModel by activityViewModels()

    private lateinit var textWeatherInformation: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_weather_tomorrow,
            container,
            false
        )
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        textWeatherInformation =
            view.findViewById(R.id.textTomorrowWeatherInformation)

        textWeatherInformation.text =
            "Loading tomorrow's weather..."

        viewModel.forecast.observe(viewLifecycleOwner) { weatherItem ->
            displayTomorrowWeather(weatherItem)
        }
    }

    private fun displayTomorrowWeather(weatherItem: WeatherItem) {

        val calendar = Calendar.getInstance()

        calendar.add(
            Calendar.DAY_OF_YEAR,
            1
        )

        val dateFormatter =
            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        val tomorrowDate =
            dateFormatter.format(calendar.time)

        val tomorrowForecasts = weatherItem.list.filter { forecast ->
            forecast.dtTxt?.startsWith(tomorrowDate) == true
        }

        if (tomorrowForecasts.isEmpty()) {
            textWeatherInformation.text =
                "No weather information is available for tomorrow."
            return
        }

        val weatherText = StringBuilder()

        for (forecast in tomorrowForecasts) {

            val hour = getHour(forecast.dtTxt)

            val temperature =
                forecast.main?.temp?.let {
                    String.format(
                        Locale.getDefault(),
                        "%.1f°C",
                        it
                    )
                } ?: "N/A"

            val description =
                forecast.weather.firstOrNull()
                    ?.description
                    ?.replaceFirstChar { character ->
                        character.uppercase()
                    }
                    ?: "No description"

            weatherText.append(
                """
                Time: $hour
                Temperature: $temperature
                Description: $description
                
                """.trimIndent()
            )
        }

        textWeatherInformation.text = weatherText.toString()
    }

    private fun getHour(dateTime: String?): String {
        if (dateTime.isNullOrBlank() || dateTime.length < 16) {
            return "Unknown"
        }

        return dateTime.substring(11, 16)
    }
}