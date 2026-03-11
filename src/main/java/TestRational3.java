public class TestRational3 {
    public static void main(String[] args) {
        Rational3 r1,r2,r3,sum1,sum2;
        double d;
        r1 = new Rational3(2,3);
        d = r1.getReal();
        System.out.println(r1.show() + " = " + d);


        r2 = new Rational3(7,8);
        d = r2.getReal();
        System.out.println(r2.show()  + " = " + d);

        r3 = new Rational3(4,5);
        d = r3.getReal();
        System.out.println(r3.show() + " = " + d);

        sum1 = r1.plus(r3);
        System.out.println(r1.show() + " + " + r3.show()
                + " = " + sum1.show()
                + " = " + sum1.getReal());

        sum2 = sum1.plus(r2);
        System.out.println(r1.show() + " + "
                + r3.show() + " + "
                + r2.show()
                + " = " + sum2.show()
                + " = " + sum2.getReal());
    }
}
