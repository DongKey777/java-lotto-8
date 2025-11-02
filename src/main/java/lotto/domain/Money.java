package lotto.domain;

public class Money {
    private final int amount;

    public Money(int amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    public int calculateLottoCount() {
        return amount / 1000;
    }

    private void validateAmount(int amount) {
        validateMinimumAmount(amount);
        validateUnit(amount);
    }

    private void validateMinimumAmount(int amount) {
        if (amount < 1000) {
            throw new IllegalArgumentException("[ERROR] 최소 천원 이상의 금액이 필요합니다.");
        }
    }

    private void validateUnit(int amount) {
        if (amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 천원 단위여야 합니다.");
        }
    }

    public int getAmount() {
        return amount;
    }
}
