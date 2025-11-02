package lotto.domain;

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
}
