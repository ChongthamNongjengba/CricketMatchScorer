public class Venue {
    private String name;
    private String city;
    private int capacity;
    private String pitchType;

    public Venue(String name, String city, int capacity, String pitchType) {
        this.name = name;
        this.city = city;
        this.capacity = capacity;
        this.pitchType = pitchType;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getPitchType() {
        return pitchType;
    }

    @Override
    public String toString() {
        return name + ", " + city + " (Capacity: " + capacity + ", Pitch: " + pitchType + ")";
    }
}