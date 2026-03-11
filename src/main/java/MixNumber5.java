public class MixNumber5 {
    private int full;
    private SesSuan5 s;
    public MixNumber5() {
        s = new SesSuan5();
    }
    public int getFull() {
        return full;
    }
    public void setFull(int full) {
        this.full = full;
    }
    public SesSuan5 getSesSuan() {
        return s;
    }

    public void setSesSuan(SesSuan5 s) {
        this.s = s;
    }
    public void setSesSuan(int s1, int s2) {
        s.setSes(s1);
        s.setSuan(s2);
    }
    public SesSuan5 getWholeInSesSuan() {
        SesSuan5 a = new SesSuan5();
        a.setSes(full * s.getSuan() + s.getSes());
        a.setSuan(s.getSuan());
        return a;
    }
    public double getWholeInValue() {
        return full + s.getResult();
    }
    public String show() {
        return full + s.show();
    }
}

