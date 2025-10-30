package lotto.controller;

import static lotto.view.InputView.readPurchaseMoney;

import java.util.Collections;
import java.util.List;
import lotto.domain.Lotto;
import lotto.domain.Money;
import lotto.util.RandomNumbersGenerator;

public class GameController {

    public GameController() {
    }

    public void run() {
        int amount = readPurchaseMoney();
        Money money = new Money(amount);
    }

    private Lotto issueLotto() {
        List<Integer> lottoNumbers = RandomNumbersGenerator.generate();
        Collections.sort(lottoNumbers);
        return new Lotto(lottoNumbers);
    }
}
