package lotto.controller;

import static lotto.view.InputView.readBonusNumber;
import static lotto.view.InputView.readPurchaseMoney;
import static lotto.view.InputView.readWinningNumbers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lotto.domain.Lotto;
import lotto.dto.LottoRankCount;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.domain.WinningNumbers;
import lotto.util.RandomNumbersGenerator;
import lotto.view.OutputView;

public class LottoController {

    public LottoController() {
    }

    public void run() {
        int amount = readPurchaseMoney();
        Money money = new Money(amount);

        LottoTicket lottoTicket = issueLottoTicket(money);

        OutputView.printIssueLottoCount(lottoTicket.getLottoCount());
        printPurchasedLottos(lottoTicket);

        WinningNumbers winningNumbers = createWinningNumbers();

        LottoResult lottoResult = lottoTicket.checkWinning(winningNumbers, money.getAmount());

        List<LottoRankCount> rankCounts = createLottoRankCounts(lottoResult);
        double profit = lottoResult.calculateProfit();

        OutputView.printWinningStatistics(rankCounts, profit);
    }

    private LottoTicket issueLottoTicket(Money money) {
        int lottoCount = money.calculateLottoCount();
        List<Lotto> lottos = issueLottos(lottoCount);
        return LottoTicket.of(lottos);
    }

    private List<Lotto> issueLottos(int count) {
        List<Lotto> lottos = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            lottos.add(issueLotto());
        }
        return lottos;
    }

    private Lotto issueLotto() {
        List<Integer> lottoNumbers = RandomNumbersGenerator.generate();
        return new Lotto(lottoNumbers);
    }

    private WinningNumbers createWinningNumbers() {
        Lotto winningLotto = new Lotto(readWinningNumbers());
        int bonusNumber = readBonusNumber();

        return new WinningNumbers(winningLotto, bonusNumber);
    }

    private void printPurchasedLottos(LottoTicket lottoTicket) {
        for (Lotto lotto : lottoTicket.getLottos()) {
            OutputView.printLotto(lotto.getNumbers());
        }
    }

    private List<LottoRankCount> createLottoRankCounts(LottoResult lottoResult) {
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
}
