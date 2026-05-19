package cls;

public class guest extends KeyValue {
    int k;
    String value;
    public guest(int k,String value){
        this.k = k;
        this.value = value;
    }

    public int getKey() {
        return this.k;
    }

    public String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }

}
