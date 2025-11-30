package entity;

public class FibonnaciClass {

    private int n;
    private Long value;
    private boolean expanded;

    public FibonnaciClass(int n) {
        this.n = n;
        this.value = null;
        this.expanded = false;
    }

    public int getN() {
        return n;
    }

    public Long getValue() {
        return value;
    }

    public void setValue(Long value) {
        this.value = value;
    }

    public boolean isExpanded() {
        return expanded;
    }

    public void setExpanded(boolean expanded) {
        this.expanded = expanded;
    }
}
