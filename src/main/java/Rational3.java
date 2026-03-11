public class Rational3 {
    int sed;
    int suan;
    public Rational3(int a, int b) {
        sed = a;
        suan = b;
    }
    public double getReal() {
        return (double) sed / suan;
    }
    public Rational3 plus(Rational3 r) {
        Rational3 tmpR;
        int tmpSed,tmpSuan;
        if (suan == r.suan) {
            tmpSed = sed + r.sed;
            tmpR = new Rational3(tmpSed,suan);
        }
        else {
            tmpSed = (sed * r.suan) + (r.sed * suan);
            tmpSuan = suan * r.suan;
            tmpR = new Rational3(tmpSed,tmpSuan);
        }
        return tmpR;
    }
    public String show() {
        return sed + "/" + suan;
    }

}
