# Multi-City Weather Service
![City](docs/city.jpg)

*A weather app in Java 25 that fetches live conditions from the Open-Meteo API for multiple cities.*

## Table of Contents

- [Features](#features)
- [Overview](#overview)
- [Usage](#usage)
- [Project Structure](#project-structure)
- [Citations](#citations)

## Features

- Live current conditions: temperature (°F), humidity (%), and wind speed (mph)
- Simple text commands: `help`, `locations`, `current`, `compare`, `summary`, `quit`
- Text-based graphs and bar charts
- City-to-city comparison
- Offline unit tests

## Overview

Want to check the weather in a few cities? This program lets you type short commands into a terminal and get the current conditions back instantly. It fetches up-to-date data from a free public weather service called Open-Meteo.

## Usage

### Prerequisites

- JDK 25
- Maven 3.9 or newer
- An internet connection (for live weather data, but not needed for the tests)

### Run

```bash
mvn compile exec:java '-Dexec.mainClass=weather.Main'
```


### Tests

```bash
mvn test
```

### Commands

| Command | What it does | Example |
| --- | --- | --- |
| `help` | Lists all commands | `help` |
| `locations` | Lists the known cities and their coordinates | `locations` |
| `current <city>` | Shows current weather for a city | `current Chicago` |
| `compare <city1> <city2>` | Compares the temperature of two cities | `compare Chicago New York` |
| `summary <city>` | Prints a one-line weather summary | `summary Los Angeles` |
| `quit` | Exits the program | `quit` |

Known cities: Chicago, Los Angeles, New York.

## Project Structure

```
CS342_Weather_Starter/
├── pom.xml                              # Maven build configuration
├── README.md
├── .gitignore
└── src/
    ├── main/java/weather/
    │   ├── Main.java                    # Starts the app
    │   ├── cli/
    │   │   └── WeatherCli.java          # Command-line interface
    │   ├── model/
    │   │   ├── Location.java            # A place to get weather for
    │   │   └── WeatherData.java         # Weather results
    │   ├── provider/
    │   │   ├── WeatherDataProvider.java        # Interface for weather data sources
    │   │   └── OpenMeteoWeatherProvider.java   # Gets data from the Open-Meteo API
    │   └── service/
    │       └── WeatherService.java      # Coordinates providers and returns weather
    └── test/java/weather/
        ├── FakeWeatherProvider.java     # Fake data source for testing
        ├── WeatherCLITest.java          # Tests for the command-line interface
        └── WeatherServiceTest.java      # Tests for the service layer
```

## Citations

- Weather data by [Open-Meteo.com](https://open-meteo.com/)
- API: <https://open-meteo.com/en/docs>
