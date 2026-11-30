package weather;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import weather.model.Location;
import weather.model.WeatherData;
import weather.service.WeatherService;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class WeatherServiceTest {
    private WeatherService service;

    @BeforeEach
    public void setUp() {
        FakeWeatherProvider provider = new FakeWeatherProvider();
        service = new WeatherService(provider);
    }

    @Test
    public void testServiceNotNull() {
        assertNotNull(service);
    }

    @Test
    public void testChicagoTemperature() {
        Location chicago = new Location("Chicago", "41.85", "-87.65");
        WeatherData data = service.getForecastForLocation(chicago);
        assertEquals(65.0, data.temperature());
    }

    @Test
    public void testChicagoWindSpeed() {
        Location chicago = new Location("Chicago", "41.85", "-87.65");
        WeatherData data = service.getForecastForLocation(chicago);
        assertEquals(12.0, data.windSpeed());
    }

    @Test
    public void testChicagoHumidity() {
        Location chicago = new Location("Chicago", "41.85", "-87.65");
        WeatherData data = service.getForecastForLocation(chicago);
        assertEquals(50.0, data.humidity());
    }

    @Test
    public void testNewYorkTemperature() {
        Location ny = new Location("New York", "40.71", "-74.01");
        WeatherData data = service.getForecastForLocation(ny);
        assertEquals(75.0, data.temperature());
    }

    @Test
    public void testLosAngelesTemperature() {
        Location la = new Location("Los Angeles", "34.05", "-118.24");
        WeatherData data = service.getForecastForLocation(la);
        assertEquals(82, data.temperature());
    }

    @Test
    public void testUnknownLocationReturnsZeroes() {
        Location unknown = new Location("Miami", "0", "0");
        WeatherData data = service.getForecastForLocation(unknown);
        assertEquals(0, data.temperature());
    }

    @Test
    public void testNullLocation() {
        WeatherData data = service.getForecastForLocation(null);
        assertNotNull(data);
        assertEquals(0, data.temperature());
    }
}
