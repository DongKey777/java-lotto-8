package lotto.controller;

import static lotto.view.InputView.readBonusNumber;
import static lotto.view.InputView.readPurchaseMoney;
import static lotto.view.InputView.readWinningNumbers;

import java.util.ArrayList;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.domain.WinningLotto;
import lotto.util.RandomNumbersGenerator;

public class LottoController {

    public LottoController() {
    }

    public void run() {
        int amount = readPurchaseMoney();
        Money money = new Money(amount);
        LottoTicket lottoTicket = purchaseLottos(money);
        WinningLotto winningNumbers = createWinningNumbers();
    }

    private LottoTicket purchaseLottos(Money money) {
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

    private WinningLotto createWinningNumbers() {
        Lotto winningLotto = new Lotto(readWinningNumbers());
        int bonusNumber = readBonusNumber();

        return new WinningLotto(winningLotto, bonusNumber);
    }
}
