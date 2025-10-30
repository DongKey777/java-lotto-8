package lotto.controller;

import static lotto.view.InputView.readPurchaseMoney;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.util.RandomNumbersGenerator;

public class LottoController {

    public LottoController() {
    }

    public void run() {
        int amount = readPurchaseMoney();
        Money money = new Money(amount);
        LottoTicket lottoTicket = purchaseLottos(money);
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
        Collections.sort(lottoNumbers);
        return new Lotto(lottoNumbers);
    }
}
