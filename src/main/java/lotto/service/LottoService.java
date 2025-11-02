package lotto.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.dto.LottoRankCount;
import lotto.util.RandomNumbersGenerator;

public class LottoService {

    public LottoTicket issueLottoTicket(Money money) {
        int lottoCount = money.calculateLottoCount();
        List<Lotto> lottos = issueLottos(lottoCount);
        return LottoTicket.of(lottos);
    }

    public List<LottoRankCount> createLottoRankCounts(LottoResult lottoResult) {
        Map<Rank, Integer> rankCounts = lottoResult.getRankCounts();

        return Rank.getWinningRanks().stream()
                .map(rank -> new LottoRankCount(
                        rank.getMatchCount(),
                        rank.hasBonus(),
                        rank.getPrize(),
                        rankCounts.getOrDefault(rank, 0)
                ))
                .collect(Collectors.toList());
    }

    private List<Lotto> issueLottos(int count) {
        return IntStream.range(0, count)
                .mapToObj(i -> issueLotto())
                .collect(Collectors.toList());
    }

    private Lotto issueLotto() {
        List<Integer> lottoNumbers = RandomNumbersGenerator.generate();
        return new Lotto(lottoNumbers);
    }

}
