package lotto.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import lotto.domain.LottoResult;
import lotto.domain.LottoTicket;
import lotto.domain.Money;
import lotto.domain.Rank;
import lotto.dto.LottoRankCount;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LottoServiceTest {

    private final LottoService lottoService = new LottoService();

    @DisplayName("금액에 맞는 개수로 로또 티켓을 발행한다")
    @ParameterizedTest
    @CsvSource({
            "1000, 1",
            "5000, 5",
            "8000, 8"
    })
    void 로또_티켓_발행(int amount, int expectedCount) {
        Money money = new Money(amount);

        LottoTicket ticket = lottoService.issueLottoTicket(money);

        assertThat(ticket.getLottoCount()).isEqualTo(expectedCount);
    }

    @DisplayName("발행된 로또는 6개의 번호를 가진다")
    @Test
    void 발행된_로또_번호_개수() {
        Money money = new Money(1000);

        LottoTicket ticket = lottoService.issueLottoTicket(money);

        assertThat(ticket.getLottos().get(0).getNumbers()).hasSize(6);
    }

    @DisplayName("LottoResult를 LottoRankCount로 변환한다")
    @Test
    void LottoRankCounts_로_변환() {
        Map<Rank, Integer> rankCounts = new EnumMap<>(Rank.class);
        rankCounts.put(Rank.FIFTH, 1);
        rankCounts.put(Rank.NONE, 7);
        LottoResult result = new LottoResult(rankCounts, 8000);

        List<LottoRankCount> lottoRankCounts = lottoService.createLottoRankCounts(result);

        assertThat(lottoRankCounts).hasSize(5);
        assertThat(lottoRankCounts.get(0).getCount()).isEqualTo(1);
    }
}