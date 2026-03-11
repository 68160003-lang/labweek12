public class Rational2 {
    int sed;
    int suan;
    public Rational2(int a, int b) {
        sed = a;
        suan = b;
    }
    public double getReal() {
        return (double) sed / suan;
    }
    public Rational2 plus(Rational2 r) {
        Rational2 tmpR;
        int tmpSed,tmpSuan;
        if (suan == r.suan) {
            tmpSed = sed + r.sed;
            tmpR = new Rational2(tmpSed,suan);
        }
        else {
            tmpSed = (sed * r.suan) + (r.sed * suan);
            tmpSuan = suan * r.suan;
            tmpR = new Rational2(tmpSed,tmpSuan);
        }
        return tmpR;
    }
    public String show() {
        return sed + "/" + suan;
    }

}
