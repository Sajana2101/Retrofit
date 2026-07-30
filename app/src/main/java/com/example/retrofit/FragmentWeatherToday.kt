package com.example.retrofit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FragmentWeatherToday : Fragment() {

    private val viewModel: WeatherItemViewModel by activityViewModels()

    private lateinit var textWeatherInformation: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(
            R.layout.fragment_weather_today,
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
            view.findViewById(R.id.textTodayWeatherInformation)

        textWeatherInformation.text = "Loading today's weather..."

        viewModel.forecast.observe(viewLifecycleOwner) { weatherItem ->
            displayTodayWeather(weatherItem)
        }
    }

    private fun displayTodayWeather(weatherItem: WeatherItem) {

        val dateFormatter =
            SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

        val todayDate = dateFormatter.format(Date())

        val todayForecasts = weatherItem.list.filter { forecast ->
            forecast.dtTxt?.startsWith(todayDate) == true
        }

        if (todayForecasts.isEmpty()) {
            textWeatherInformation.text =
                "No weather information is available for today."
            return
        }

        val weatherText = StringBuilder()

        for (forecast in todayForecasts) {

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