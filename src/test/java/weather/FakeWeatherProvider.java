package weather;

import weather.model.Location;
import weather.model.WeatherData;
import weather.provider.WeatherDataProvider;

public class FakeWeatherProvider implements WeatherDataProvider {

    @Override
    public WeatherData getForecast(Location location) {
            if (location == null) {
                return new WeatherData(0, 0, 0);
            }

            String cityName = location.city();

            if (cityName.equalsIgnoreCase("Chicago")) {
                return new WeatherData(65, 12, 50);
            }
            if (cityName.equalsIgnoreCase("New York")) {
                return new WeatherData(75, 8.5, 40);
            }
            if (cityName.equalsIgnoreCase("Los Angeles")) {
                return new WeatherData(82, 5, 30);
            }

            return new WeatherData(0, 0, 0);
    }
}
