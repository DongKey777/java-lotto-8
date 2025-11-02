package lotto.domain;

import java.util.Map;

public class LottoResult {
    private final Map<Rank, Integer> lottoResult;
    private final int purchaseAmount;

    public LottoResult(Map<Rank, Integer> lottoResult, int purchaseAmount) {
        this.lottoResult = lottoResult;
        this.purchaseAmount = purchaseAmount;
    }
}
