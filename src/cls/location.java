package cls;

public class
location extends KeyValue {
    private int l;
    private String value;

    public location(int l, String value) {
        this.l = l;
        this.value = value;
    }

    public int getKey() {
        return this.l;
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }
}
