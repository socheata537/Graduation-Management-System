package cls;

public class university extends KeyValue {
    private int id; // Renamed for clarity
    private String value;

    public university(int id, String value) {
        this.id = id;
        this.value = value;
    }

    @Override
    public int getKey() {
        return this.id; // Return the id
    }

    public String getValue() {
        return this.value; // Return the value if needed
    }

    @Override
    public String toString() {
        return this.value; // Displayed in JComboBox
    }
}