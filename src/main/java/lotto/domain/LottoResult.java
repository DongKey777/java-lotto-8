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
        int totalPrize = 0;
        for (Map.Entry<Rank, Integer> entry : lottoResult.entrySet()) {
            Rank rank = entry.getKey();
            Integer count = entry.getValue();
            totalPrize += rank.getPrize() * count;
        }
        return totalPrize;
    }

    public double calculateProfit() {
        return (double) getTotalPrize() / purchaseAmount * 100;
    }

    public Map<Rank, Integer> getRankCounts() {
        return new EnumMap<>(lottoResult);
    }
}
