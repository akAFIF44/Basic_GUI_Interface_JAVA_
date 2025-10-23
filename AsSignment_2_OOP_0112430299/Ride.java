public class Ride {
    private String driver;
    private String source;
    private String destination;
    private int distance;
    private final int rate = 20;
    private int fare;

    public Ride(String driver, String source, String destination, int distance) {
        this.driver = driver;
        this.source = source;
        this.destination = destination;
        this.distance = distance;
        this.fare = distance * rate;
    }

    public String getDriver() {
        return driver;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
    }

    public int getDistance() {
        return distance;
    }

    public int getRate() {
        return rate;
    }

    public int getFare() {
        return fare;
    }

    @Override
    public String toString() {
        return "Ride Completed!\n" +
                "Driver: " + driver + "\n" +
                "From: " + source + "\n" +
                "To: " + destination + "\n" +
                "Distance: " + distance + " km\n" +
                "Rate: " + rate + " BDT/km\n" +
                "Total Fare: " + fare + " BDT\n";
    }
}

