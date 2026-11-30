package weather;

import weather.model.Location;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import weather.cli.WeatherCli;
import weather.provider.OpenMeteoWeatherProvider;
import weather.provider.WeatherDataProvider;
import weather.service.WeatherService;

import static java.lang.IO.println;

// STARTER CODE:
// This class intentionally contains several responsibilities.
// Refactor it into the required model, provider, service, and CLI packages.

public class Main {

    public static void main(String[] args) {
        //Create provider
        WeatherDataProvider provider = new OpenMeteoWeatherProvider();

        //Create service and implement provider
        WeatherService service = new WeatherService(provider);

        //Create CLI and implement service
        WeatherCli cli = new WeatherCli(service);

        cli.start();


    }
}
