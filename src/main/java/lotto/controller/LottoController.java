package lotto.controller;

import static lotto.view.InputView.readBonusNumber;
import static lotto.view.InputView.readPurchaseMoney;
import static lotto.view.InputView.readWinningNumbers;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.domain.WinningNumbers;
import lotto.dto.LottoRankCount;
import lotto.service.LottoService;
import lotto.view.OutputView;

public class LottoController {
    private final LottoService lottoService;

    public LottoController(LottoService lottoService) {
        this.lottoService = lottoService;
    }

    public void run() {
        int amount = readPurchaseMoney();
        Money money = new Money(amount);

        LottoTicket lottoTicket = lottoService.issueLottoTicket(money);

        OutputView.printIssueLottoCount(lottoTicket.getLottoCount());
        printPurchasedLottos(lottoTicket);

        WinningNumbers winningNumbers = createWinningNumbers();
        LottoResult lottoResult = lottoTicket.checkWinning(winningNumbers, money.getAmount());

        List<LottoRankCount> rankCounts = lottoService.createLottoRankCounts(lottoResult);
        double profit = lottoResult.calculateProfit();

        OutputView.printWinningStatistics(rankCounts, profit);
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


}
