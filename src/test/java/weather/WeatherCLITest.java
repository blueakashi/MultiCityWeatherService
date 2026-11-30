package weather;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import weather.cli.WeatherCli;
import weather.service.WeatherService;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;


class WeatherCLITest {
    private WeatherService service;

    @BeforeEach
    public void setUp() {
        FakeWeatherProvider provider = new FakeWeatherProvider();
        service = new WeatherService(provider);
    }

    @Test
    public void testCliNotNull() {
        WeatherCli cli = new WeatherCli(service);
        assertNotNull(cli);
    }

    @Test
    public void testHelpCommand() {
        String input = "help\nquit\n";
        String output = runCli(input);
        assertTrue(output.contains("Available commands:"));
    }

    @Test
    public void testLocationsCommand() {
        String input = "locations\nquit\n";
        String output = runCli(input);
        assertTrue(output.contains("Chicago"));
    }

    @Test
    public void testCurrentCommand() {
        String input = "current Chicago\nquit\n";
        String output = runCli(input);
        assertTrue(output.contains("Chicago"));
    }

    @Test
    public void testCompareCommand() {
        String input = "compare Chicago New York\nquit\n";
        String output = runCli(input);
        assertTrue(output.contains("Weather Comparison:"));
    }

    @Test
    public void testSummaryCommand() {
        String input = "summary Chicago\nquit\n";
        String output = runCli(input);
        assertTrue(output.contains("Summary for Chicago:"));
    }

    private String runCli(String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        System.setIn(in);
        System.setOut(new PrintStream(out));

        WeatherCli cli = new WeatherCli(service);
        cli.start();

        return out.toString();
    }
}
