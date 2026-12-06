package api.config;

public final class ApiConfig {

    private static final String DEFAULT_BASE_URL =
            "https://jsonplaceholder.typicode.com";

    private ApiConfig() {
    }

    public static String getBaseUrl() {

        String customUrl = System.getProperty("baseUrl");

        if (customUrl != null && !customUrl.isBlank()) {
            return customUrl;
        }

        String environment =
                System.getProperty("env", "dev").toLowerCase();

        switch (environment) {
            case "dev":
            case "qa":
            case "staging":
                return DEFAULT_BASE_URL;

            default:
                throw new IllegalArgumentException(
                        "Unknown environment: " + environment
                );
        }
    }

    public static String getToken() {
        return System.getProperty("api.token", "");
    }
}