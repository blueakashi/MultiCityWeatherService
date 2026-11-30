package weather.service;

import weather.model.Location;
import weather.model.WeatherData;
import weather.provider.WeatherDataProvider;
import java.util.List;

public class WeatherService {
    private final WeatherDataProvider provider;

    public WeatherService(WeatherDataProvider provider) {
        this.provider = provider;
    }

    public WeatherData getForecastForLocation(Location location) {
        return provider.getForecast(location);
    }
}
