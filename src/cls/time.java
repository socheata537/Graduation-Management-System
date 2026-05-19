package cls;

public class
time extends KeyValue {
    private int t;
    private String value;

    public time(int t, String value) {
        this.t = t;
        this.value = value;
    }

    public int getKey() {
        return this.t;
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }
}




