package lotto.controller;

import static lotto.view.InputView.readBonusNumber;
import static lotto.view.InputView.readPurchaseMoney;
import static lotto.view.InputView.readWinningNumbers;

import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.domain.Profit;
import lotto.domain.WinningNumbers;
import lotto.dto.LottoRankCount;
import lotto.service.LottoMatchService;
import lotto.service.LottoService;
import lotto.view.OutputView;

public class LottoController {
    private final LottoService lottoService;
    private final LottoMatchService lottoMatchService;

    public LottoController(LottoService lottoService, LottoMatchService lottoMatchService) {
        this.lottoService = lottoService;
        this.lottoMatchService = lottoMatchService;
    }

    public void run() {
        Money money = inputMoney();
        LottoTicket lottoTicket = lottoService.issueLottoTicket(money);

        printPurchasedLottos(lottoTicket);

        WinningNumbers winningNumbers = inputWinningNumbers();

        LottoResult lottoResult = lottoMatchService.match(lottoTicket, winningNumbers, money.getAmount());

        List<LottoRankCount> rankCounts = lottoService.createLottoRankCounts(lottoResult);
        Profit profit = lottoResult.calculateProfit();

        OutputView.printWinningStatistics(rankCounts, profit.getRate());
    }

    private Money inputMoney() {
        while (true) {
            try {
                return new Money(readPurchaseMoney());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private WinningNumbers inputWinningNumbers() {
        while (true) {
            try {
                Lotto winningLotto = new Lotto(readWinningNumbers());
                int bonusNumber = readBonusNumber();
                return new WinningNumbers(winningLotto, bonusNumber);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void printPurchasedLottos(LottoTicket lottoTicket) {
        OutputView.printIssueLottoCount(lottoTicket.getLottoCount());
        lottoTicket.getLottos().stream()
                .map(Lotto::getNumbers)
                .forEach(OutputView::printLotto);
    }
}
