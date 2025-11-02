package lotto.domain;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class LottoTicket {
    private final List<Lotto> lottos;

    private LottoTicket(List<Lotto> lottos) {
        validate(lottos);
        this.lottos = new ArrayList<>(lottos);
    }

    public static LottoTicket of(List<Lotto> lottos) {
        return new LottoTicket(lottos);
    }

    public LottoResult checkWinning(WinningNumbers winningNumbers, int purchaseAmount) {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);

        for (Lotto lotto : lottos) {
            Rank rank = winningNumbers.checkRank(lotto);
            rankCounts.put(rank, rankCounts.getOrDefault(rank, 0) + 1);
        }

        return new LottoResult(rankCounts, purchaseAmount);
    }

    public List<Lotto> getLottos() {
        return new ArrayList<>(lottos);
    }

    public int getLottoCount() {
        return lottos.size();
    }

    private void validate(List<Lotto> lottos) {
        if (lottos == null || lottos.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 로또를 1개 이상 구매해야 합니다.");
        }
    }
}
