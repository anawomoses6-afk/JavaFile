public class Enumdone {

    public enum Enum {

        SOUTHSOUTH("Akwa-Ibom", "Bayelsa", "Cross River", "Delta", "Edo", "Rivers"),

        NORTHEAST("Adamawa", "Bauchi", "Borno", "Gombe", "Taraba", "Yobe"),

        NORTHCENTRAL("Benue", "FCT", "Kogi", "Kwara", "Nasarawa", "Niger", "Plateau"),

        SOUTHEAST("Abia", "Anambra", "Ebonyi", "Enugu", "Imo"),

        SOUTHWEST("Ekiti", "Lagos", "Osun", "Ondo", "Ogun", "Oyo"),

        NORTHWEST("Kaduna", "Katsina", "Kano", "Kebbi", "Sokoto", "Jigawa", "Zamfara");

        // Array to store the states
        private final String[] states;

        // Constructor
        Enum(String... states) {
            this.states = states;
        }

        // Getter method
        public String[] getZone() {
            return states;
        }
    }
}