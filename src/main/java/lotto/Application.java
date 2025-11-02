package lotto;

import lotto.controller.LottoController;
import lotto.service.LottoMatchService;
import lotto.service.LottoIssueService;

public class Application {
    public static void main(String[] args) {
        LottoIssueService lottoIssueService = new LottoIssueService();
        LottoMatchService lottoMatchService = new LottoMatchService();

        LottoController lottoController = new LottoController(lottoIssueService, lottoMatchService);
        lottoController.run();
    }
}
