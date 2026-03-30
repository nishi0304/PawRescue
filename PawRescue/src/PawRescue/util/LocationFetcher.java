package PawRescue.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class LocationFetcher {

    public static String[] getLocation() {
        try {
            URL url = new URL("https://ipwho.is/");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(8000);
            connection.setReadTimeout(8000);

            int responseCode = connection.getResponseCode();
            if (responseCode != 200) {
                System.out.println("HTTP Error Code: " + responseCode);
                return null;
            }

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            String json = response.toString();
            System.out.println("Location API Response: " + json);

            if (json.contains("\"success\":false")) {
                return null;
            }

            String latitude = extractNumber(json, "\"latitude\":");
            String longitude = extractNumber(json, "\"longitude\":");
            String city = extractString(json, "\"city\":\"");
            String region = extractString(json, "\"region\":\"");

            return new String[]{latitude, longitude, city, region};

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String extractNumber(String json, String key) {
        int start = json.indexOf(key);
        if (start == -1) return "";
        start += key.length();

        int endComma = json.indexOf(",", start);
        int endBrace = json.indexOf("}", start);

        int end;
        if (endComma == -1) {
            end = endBrace;
        } else if (endBrace == -1) {
            end = endComma;
        } else {
            end = Math.min(endComma, endBrace);
        }

        if (end == -1) return "";
        return json.substring(start, end).trim();
    }

    private static String extractString(String json, String key) {
        int start = json.indexOf(key);
        if (start == -1) return "";
        start += key.length();

        int end = json.indexOf("\"", start);
        if (end == -1) return "";

        return json.substring(start, end).trim();
    }
}