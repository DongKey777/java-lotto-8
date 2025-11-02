package lotto.domain;

import java.util.EnumMap;
import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> lottoResult;
    private final int purchaseAmount;

    public LottoResult(Map<Rank, Integer> lottoResult, int purchaseAmount) {
        this.lottoResult = lottoResult;
        this.purchaseAmount = purchaseAmount;
    }

    public int getTotalPrize() {
        return lottoResult.entrySet().stream()
                .mapToInt(entry -> entry.getKey().getPrize() * entry.getValue())
                .sum();
    }

    public double calculateProfit() {
        return (double) getTotalPrize() / purchaseAmount * 100;
    }

    public Map<Rank, Integer> getRankCounts() {
        return new EnumMap<>(lottoResult);
    }
}
