public class Rational4 {
        int sed;
        int suan;

        public Rational4(int a, int b) {
            sed = a;
            suan = b;
        }

        public double getReal() {
            return (double) sed / suan;
        }

        public Rational4 plus(Rational4 r) {
            Rational4 tmpR;
            int tmpSed, tmpSuan;

            if (suan == r.suan) {
                tmpSed = sed + r.sed;
                tmpR = new Rational4(tmpSed, suan);
            }
            else {
                tmpSed = (sed * r.suan) + (r.sed * suan);
                tmpSuan = suan * r.suan;
                tmpR = new Rational4(tmpSed, tmpSuan);
            }
            return tmpR;
        }

        public Rational4 sub(Rational4 r) {
            Rational4 tmpR;
            int tmpSed, tmpSuan;

            if (suan == r.suan) {
                tmpSed = sed - r.sed;
                tmpR = new Rational4(tmpSed, suan);
            }
            else {
                tmpSed = (sed * r.suan) - (r.sed * suan);
                tmpSuan = suan * r.suan;
                tmpR = new Rational4(tmpSed, tmpSuan);
            }
            return tmpR;
        }

        public String show() {
            return sed + "/" + suan;
        }
    }
