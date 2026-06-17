package io.github.marcsw.tempmail;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.logging.Level;
import java.util.stream.Collectors;

public record Config(String authToken, String apiUrl, Level logLevel, List<Integer> validStatusCodes, Duration timeout) {

    public static Config Test() {
        Properties properties = new Properties();

        try (InputStream input = Config.class.getClassLoader().getResourceAsStream("application.properties")) {
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config", e);
        }

        return new Config(
                properties.getProperty("token"),
                properties.getProperty("api.url"),
                Level.parse(properties.getProperty("log.level")),
                Arrays.stream(properties.getProperty("valid.status.codes").split(","))
                        .map(Integer::parseInt)
                        .collect(Collectors.toList()),
                Duration.ofMillis(Integer.parseInt(properties.getProperty("timeout")))
        );
    }

    public static Config Default() {
        return new Config(
                null,
                "https://api.mail.gw",
                Level.WARNING,
                List.of(200, 201, 204),
                Duration.ofMillis(8000)
        );
    }
}