package lotto.domain;

import static lotto.constants.LottoPrice.MINIMUM_AMOUNT;
import static lotto.constants.LottoPrice.PRICE;

public class Money {
    private final int amount;

    public Money(int amount) {
        validateAmount(amount);
        this.amount = amount;
    }

    public int calculateLottoCount() {
        return amount / PRICE;
    }

    public int getAmount() {
        return amount;
    }

    private void validateAmount(int amount) {
        validateMinimumAmount(amount);
        validateUnit(amount);
    }

    private void validateMinimumAmount(int amount) {
        if (amount < MINIMUM_AMOUNT) {
            throw new IllegalArgumentException("[ERROR] 최소 천원 이상의 금액이 필요합니다.");
        }
    }

    private void validateUnit(int amount) {
        if (amount % PRICE != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 천원 단위여야 합니다.");
        }
    }
}
