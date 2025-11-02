package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoMatchService;
import lotto.service.LottoService;

public class Application {
    public static void main(String[] args) {
        LottoService lottoService = new LottoService();
        LottoMatchService lottoMatchService = new LottoMatchService();

        LottoController lottoController = new LottoController(lottoService, lottoMatchService);
        lottoController.run();
    }
}
