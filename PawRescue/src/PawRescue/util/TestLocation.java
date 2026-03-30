package PawRescue.util;

public class TestLocation {
    public static void main(String[] args) {
        String[] location = LocationFetcher.getLocation();

        if (location == null) {
            System.out.println("Location fetch failed");
        } else {

            System.out.println("Latitude: " + location[0]);
            System.out.println("Longitude: " + location[1]);

            if (location.length > 2) {
                System.out.println("City: " + location[2]);
                System.out.println("Region: " + location[3]);
            } else {
                System.out.println("City/Region not available");
            }
        }
    }
}