public class TestRational2 {
    public static void main(String[] args) {
        Rational2 r1,r2,r3,r4,r5;
        double d1,d2;
        r1 = new Rational2(1,2);
        d1 = r1.getReal();
        System.out.println(r1.show() + " = " + d1);


        r2 = new Rational2(4,3);
        d2 = r2.getReal();
        System.out.println(r2.show()  + " = " + d2);

        r3 = new Rational2(3,2);

        r4 = r1.plus(r3);
        System.out.println(r4.show());

        r5 = r1.plus(r2);
        System.out.println(r5.show());
    }
}
