package weather.provider;

import weather.model.Location;
import weather.model.WeatherData;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.IO.println;

public class OpenMeteoWeatherProvider implements WeatherDataProvider {
    @Override
    public WeatherData getForecast(Location location) {
        try (HttpClient client = HttpClient.newHttpClient()) {
                String url = "https://api.open-meteo.com/v1/forecast?latitude=" + location.lat()
                        + "&longitude=" + location.lon()
                        + "&current=temperature_2m,relative_humidity_2m,wind_speed_10m"
                        + "&temperature_unit=fahrenheit&wind_speed_unit=mph";

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(url))
                        .GET()
                        .build();

                HttpResponse<String> response =
                        client.send(request, HttpResponse.BodyHandlers.ofString());

                if (response.statusCode() == 200) {
                    double temp = parseMetric(response.body(), "temperature_2m");
                    double wind = parseMetric(response.body(), "wind_speed_10m");
                    double humidity = parseMetric(response.body(), "relative_humidity_2m");
                    return new WeatherData(temp, wind, humidity);
                } else {
                    println("⚠️ " + location.city()
                            + " API Error: Code " + response.statusCode());
                }
            }
         catch (Exception e) {
            println("❌ Operational Error: " + e.getMessage());
        }

        return new WeatherData(0, 0, 0);
    }
    private double parseMetric(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + key + "\":\\s*([0-9.-]+)");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        return 0.0;
    }
    }

