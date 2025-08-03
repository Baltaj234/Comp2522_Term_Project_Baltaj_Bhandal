package wordgame;

//imported classes
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;


/**
 * The World class.
 * Loads all the files and checks for errors.
 * Provides helper methods to get data from the countries hashmap.
 * @author Baltaj Bhandal
 * @version 1.0
 */
 final class World {

    /**
     * Instance variable to hold country facts.
     * Each country has three facts.
     */
    private static final int countryFacts = 3;

    /**
     * Map to hold the countries
     */
    private final Map<String, Country> countries;

    /**
     * The constructor for the class.
     * Initializes the countries as a hashmap.
     */
    public World() {
        countries = new HashMap<>();
        loadCountries();
    }

    /**
     * Method to load the countries from the provided file.
     */
    private void loadCountries() {
        File folder = new File("src/Resources");
        File[] files = folder.listFiles();
        // checking for null values
        if (files != null) {


            for (File file : files) {
                if (file.getName().endsWith(".txt")) {
                    try
                            (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                        String line;
                        String countryName = "";
                        String capitalCity = "";
                        ArrayList<String> facts = new ArrayList<>();
                        int factCount = 0;  // To count facts for each country

                        while ((line = reader.readLine()) != null) {
                            line = line.trim();  // Remove leading/trailing spaces

                            // Skip empty lines
                            if (line.isEmpty()) continue;

                            // If we are parsing the first line (Country:Capital)
                            if (countryName.isEmpty() && capitalCity.isEmpty()) {
                                String[] parts = line.split(":");
                                if (parts.length == 2) {
                                    countryName = parts[0].trim();
                                    capitalCity = parts[1].trim();

                                } else {
                                    System.out.println("Skipping invalid first line in file: " + file.getName());
                                    continue; // Skip to the next line if the first line format is incorrect
                                }
                            } else {
                                // Collect facts for the country
                                facts.add(line);
                                factCount++;

                                // After 3 facts, save the country and reset for the next one
                                if (factCount == countryFacts) {

                                    countries.put(countryName.trim().toLowerCase(),
                                            new Country(countryName, capitalCity, facts));

                                    // Reset for the next country
                                    countryName = "";
                                    capitalCity = "";
                                    facts.clear();
                                    factCount = 0;
                                }
                            }
                        }

                        // Handle the last country in case it doesn't end with 3 facts exactly
                        if (!facts.isEmpty()) {

                            countries.put(countryName.trim().toLowerCase(),
                                    new Country(countryName, capitalCity, facts));

                        }

                    } catch (final IOException e) {
                        System.out.println("Error reading file: " + file.getName());
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /**
     * Retrieves a Country object from the internal map based on its name.
     * @param countryName The name of the country to retrieve.
     * @return The Country object corresponding to the given name
     */
    public Country getCountry(final String countryName) {
        return countries.get(countryName);
    }
    /**
     * Gets a random country name from the list of loaded countries.
     * @return A randomly selected country name.
     */
    public String getRandomCountryName() {
        if (countries.isEmpty()) {
            throw new IllegalStateException("No countries available in the world.");
        }
        String[] keys = countries.keySet().toArray(new String[0]);
        return keys[new Random().nextInt(keys.length)];
    }

    /**
     * Gets a random capital city from the list of loaded countries.
     * @return A randomly selected capital city name.
     */
    public String getRandomCapitalCity() {
        if (countries.isEmpty()) {
            throw new IllegalStateException("No countries available in the world.");
        }
        Object[] values = countries.values().toArray();
        Country randomCountry = (Country) values[new Random().nextInt(values.length)];
        return randomCountry.getCapitalCityName();
    }

    /**
     * Gets a random fact about a randomly selected country.
     * @return A randomly selected fact about a randomly chosen country.
     */
    public String getRandomFact() {
        if (countries.isEmpty()) {
            throw new IllegalStateException("No countries available in the world.");
        }
        Country[] values = countries.values().toArray(new Country[0]);
        Country randomCountry = values[new Random().nextInt(values.length)];
        String[] facts = randomCountry.getFacts();
        if (facts.length == 0) {
            throw new IllegalStateException("Selected country has no facts.");
        }
        return facts[new Random().nextInt(facts.length)];
    }



}