package cls;

public class department extends KeyValue {
    private int d;
    private String value;

    public department(int d, String value) {
        this.d = d;
        this.value = value;
    }

    public int getKey() {
        return this.d;
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }
}
