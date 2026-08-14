package dollarConverter;
public class CurrencyConverter {
    public static final double IOF = 0.06;

    public static double conversao (double dollarPrice, double boughtDollars) {
        return dollarPrice * (1 + IOF) * boughtDollars;
    }
}
