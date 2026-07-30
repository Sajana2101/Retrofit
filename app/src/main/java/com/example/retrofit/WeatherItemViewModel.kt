package com.example.retrofit

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class WeatherItemViewModel : ViewModel() {

    private val _forecast = MutableLiveData<WeatherItem>()
    val forecast: LiveData<WeatherItem> = _forecast

    fun getForecast(city: String, units: String)  {
        viewModelScope.launch {
            try {
                val weatherData =
                    RetrofitClient.weatherService.getForecast(
                        city,
                        "c3e9772210ce54d8b89185dd11bd4b1b",
                        units
                    )

                _forecast.value = weatherData

            } catch (e: Exception) {
                Log.e("WEATHER", "Forecast error: ${e.message}", e)
            }
        }
    }
}