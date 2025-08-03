package wordgame;

// imported class
import java.util.ArrayList;

/**
 * Represents a single country in the WordGame.
 * @author Baltaj Bhandal
 * @version 1.0
 */
   final class Country {
    /**
     * Represents the name of a country.
     */
   private final String countryName;
    /**
     * Represents the capital city of a country.
     */
   private final String capitalCityName;
    /**
     * Represents the facts of a country.
     */
   private final String[] facts;

 /**
  * The constructor that constructs a country.
  * @param countryName Name of the country
  * @param capitalCityName The capital city of the country
  * @param facts The facts about the country
  */
 Country(final String countryName, final String capitalCityName, final ArrayList<String> facts) {
     this.countryName = countryName;
     this.capitalCityName = capitalCityName;
    this.facts = facts.toArray(new String[0]);
   }


    /**
     * Accessor for the name of the country.
     * @return The name of the country
     */
   protected String getCountryName() {
       return countryName;
   }

    /**
     * Accessor for the capital city of a country.
     * @return The capital city of the country
     */
   protected String getCapitalCityName() {

       return capitalCityName;
   }

    /**
     * Accessor for the facts of a country.
     * @return The facts for the country
     */
   protected String[] getFacts() {

       return facts;
   }

}
