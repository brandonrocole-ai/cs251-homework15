
package edu.uwm.cs251;

/**
 * Represents an immutable rational number in reduced form.
 */
public final class Rational implements Comparable<Rational> {

    private final int numerator;
    private final int denominator;

    /** The rational number zero. */
    public static final Rational ZERO = new Rational(0);

    /** The rational number one. */
    public static final Rational ONE = new Rational(1);

    /** The rational number one-half. */
    public static final Rational HALF = new Rational(1, 2);

    public static final Rational TWO = new Rational(2);

    /**
     * Constructs a rational number from an integer.
     * @param n the integer
     */
    public Rational(int n) {
        this(n, 1);
    }

    public Rational(int m, int n) {
        this((long) m, (long) n);
    }

    /**
     * Reduces a fraction and checks whether it can be represented
     * using two integers.
     */

    private Rational(long m, long n) {
        if (n == 0) {
            throw new ArithmeticException("Zero denominator");
        }

        long divisor = gcd(m, n);

        m /= divisor;
        n /= divisor;

        if (n < 0) {
            m = -m;
            n = -n;
        }

        if (m < Integer.MIN_VALUE || m > Integer.MAX_VALUE
                || n > Integer.MAX_VALUE) {
            throw new ArithmeticException("Rational overflow");
        }

        numerator = (int) m;
        denominator = (int) n;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    public static Rational fromString(String s) {
        int slash = s.indexOf('/');

        if (slash < 0) {
            throw new IllegalArgumentException("Missing slash");
        }

        int m = Integer.parseInt(s.substring(0, slash));
        int n = Integer.parseInt(s.substring(slash + 1));

        return new Rational(m, n);
    }

    public double asDouble() {
        return (double) numerator / denominator;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Rational)) {
            return false;
        }

        Rational other = (Rational) obj;

        return numerator == other.numerator
                && denominator == other.denominator;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(asDouble());
    }

    @Override
    public int compareTo(Rational other) {
        long left = (long) numerator * other.denominator;
        long right = (long) other.numerator * denominator;

        return Long.compare(left, right);
    }

    public Rational add(Rational other) {
        long m = (long) numerator * other.denominator
                + (long) other.numerator * denominator;

        long n = (long) denominator * other.denominator;

        return new Rational(m, n);
    }

    public Rational neg() {
        return new Rational(-(long) numerator, denominator);
    }

    public Rational mul(Rational other) {
        long m = (long) numerator * other.numerator;
        long n = (long) denominator * other.denominator;

        return new Rational(m, n);
    }

    public Rational inv() {
        return new Rational((long) denominator, numerator);
    }


    public static long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }

        return Math.abs(a);
    }

}
