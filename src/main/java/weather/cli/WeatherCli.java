package weather.cli;

import weather.model.Location;
import weather.model.WeatherData;
import weather.service.WeatherService;

import java.util.List;
import java.util.Scanner;

import static java.lang.IO.println;

public class WeatherCli {
    private final WeatherService service;

    public WeatherCli(WeatherService service) {
        this.service = service;
    }

    public void start() {
        println("🌤️ Initializing Real-Time Multi-City Weather Service...");
        println("Type 'help' to see available commands.");

        Scanner scanner = new Scanner(System.in);

        List<Location> locations = List.of(
                new Location("Chicago", "41.85", "-87.65"),
                new Location("Los Angeles", "34.05", "-118.24"),
                new Location("New York", "40.71", "-74.01")
        );

        while (true) {
            System.out.print("\nweather> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("quit")) {
                println("Exiting weather service.");
                break;
            }
            else if (input.equalsIgnoreCase("help")) {
                printHelp();
            }
            else if (input.equalsIgnoreCase("locations")) {
                printLocations(locations);
            }
            else if (input.startsWith("current")) {
                String cityName = input.replace("current", "").trim();
                handleCurrent(cityName, locations);
            }
            else if (input.startsWith("compare")) {
                String args = input.replace("compare", "").trim();
                handleCompare(args, locations);
            }
            else if (input.startsWith("summary")) {
                String cityName = input.replace("summary", "").trim();
                handleSummary(cityName, locations);
            }
            else {
                println("Unknown command.");
            }
    }
    }

    private void printHelp() {
        println("Available commands:");
        println("help - Display available commands");
        println("locations - List known locations");
        println("current <location> - Show current weather for a city");
        println("compare <loc1> <loc2> - Compare weather between two cities");
        println("summary <location> - Produce a short weather summary");
        println("quit - Exit the application");
    }

    private void printLocations(List<Location> locations) {
        println("Locations:");

        for (Location location : locations) {
            println(location.city() + " Lat: " + location.lat() + ", Lon: " + location.lon());
        }
    }

    private void handleCurrent(String cityName, List<Location> locations) {
        Location found = findLocation(cityName, locations);
        if (found == null) return;

        WeatherData data = service.getForecastForLocation(found);

        renderBar(found.city(), data.temperature());
        println("Humidity: " + data.humidity() + "%");
        println("Wind Speed: " + data.windSpeed() + " mph");
    }

    private Location findLocation(String cityName, List<Location> locations) {
        for (int i = 0; i < locations.size(); i++) {
            Location loc = locations.get(i);
            if (loc.city().equalsIgnoreCase(cityName)) {
                return loc;
            }
        }

        println("Unknown location.");
        return null;
    }

    private void handleCompare(String args, List<Location> locations) {
        Location location1 = null;
        Location location2 = null;

        for (Location location : locations) {
            if (args.toLowerCase().contains(location.city().toLowerCase())) {
                if (location1 == null) {
                    location1 = location;
                } else {
                    location2 = location;
                    break;
                }
            }
        }
        if (location1 == null || location2 == null) {
            println("Invalid location for either location.");
            return;
        }

        WeatherData data1 = service.getForecastForLocation(location1);
        WeatherData data2 = service.getForecastForLocation(location2);

        println("Weather Comparison:");
        renderBar(location1.city(), data1.temperature());
        renderBar(location2.city(), data2.temperature());

        double diff = data1.temperature() - data2.temperature();
        if (diff > 0) {
            println(location1.city() + " is " + String.format("%.1f", diff) + "°F warmer than " + location2.city() + ".");
        }
        else if (diff < 0) {
            println(location2.city() + " is " + String.format("%.1f", Math.abs(diff)) + "°F warmer than " + location1.city() + ".");
        }
        else {
            println("Both cities currently have the same temperature.");
        }
    }

    private void handleSummary(String cityName, List<Location> locations) {
        Location found = findLocation(cityName, locations);
        if (found == null) {
            return;
        }

        WeatherData data = service.getForecastForLocation(found);
        println("Summary for " + found.city() + ":");
        println("  " + found.city() + " temperature is " + data.temperature()
                + "°F with humidity at " + data.humidity() + "% and wind speed at "
                + data.windSpeed() + " mph.");
    }

    private void renderBar (String city, double temp) {
        System.out.printf("%-15s | %5.1f°F [", city, temp);
        int barLength = (int) Math.max(0, temp / 2);

        for (int j = 0; j < barLength; j++) {
            System.out.print("■");
        }
        for (int j = barLength; j < 40; j++) {
            System.out.print(" ");
        }
        println("]");
    }
}
