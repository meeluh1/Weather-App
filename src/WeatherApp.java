import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class WeatherApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter city name: ");
        String city = sc.nextLine();

        String apiKey = "3ebb52067e2a53b6ef7b35b0a906bbf2";
        String urlString = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";

        try {
            URL url = new URL(urlString);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.connect();

            Scanner input = new Scanner(url.openStream());
            StringBuilder jsonResponse = new StringBuilder();

            while (input.hasNext()) {
                jsonResponse.append(input.nextLine());
            }
            input.close();

            JSONObject obj = new JSONObject(jsonResponse.toString());

            JSONObject main = obj.getJSONObject("main");
            double temp = main.getDouble("temp");
            int humidity = main.getInt("humidity");

            String condition = obj.getJSONArray("weather").getJSONObject(0).getString("description");

            System.out.println("\n🌤 Weather in " + city + ":");
            System.out.println("Temperature: " + temp + "°C");
            System.out.println("Humidity: " + humidity + "%");
            System.out.println("Condition: " + condition);

        } catch (Exception e) {
            System.out.println("❌ Error fetching weather: " + e.getMessage());
        }
    }
}