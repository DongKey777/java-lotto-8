package lotto.domain;

public class Profit {
    private final double rate;

    private Profit(double rate) {
        this.rate = rate;
    }

    public static Profit of(int totalPrize, int purchaseAmount) {
        double rate = (double) totalPrize / purchaseAmount * 100;
        return new Profit(rate);
    }

    public double getRate() {
        return rate;
    }
}