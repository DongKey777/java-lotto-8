package lotto.view;

import java.util.List;
import java.util.stream.Collectors;
import lotto.dto.LottoRankCount;

public class OutputView {
    public static final String PURCHASE_COUNT = "\n%d개를 구매했습니다.";
    public static final String STATISTICS_HEADER = "\n당첨 통계\n---";
    public static final String PROFIT_RATE = "총 수익률은 %.1f%%입니다.";
    public static final String RANK_COUNT = "%d개 일치%s(%,d원) - %d개";
    public static final String BONUS_MATCH = ", 보너스 볼 일치 ";
    public static final String NO_BONUS = " ";

    public static void printIssueLottoCount(int count) {
        System.out.printf(PURCHASE_COUNT + "%n", count);
    }

    public static void printLotto(List<Integer> numbers) {
        String formattedNumbers = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println(formattedNumbers);
    }

    public static void printWinningStatistics(List<LottoRankCount> lottoRankCounts, double profit) {
        System.out.println(STATISTICS_HEADER);
        lottoRankCounts.forEach(OutputView::printRankCount);
        System.out.printf(PROFIT_RATE + "%n", profit);
    }

    private static void printRankCount(LottoRankCount rankCount) {
        String bonusText = rankCount.hasBonus() ? BONUS_MATCH : NO_BONUS;
        System.out.printf(RANK_COUNT + "%n",
                rankCount.getMatchCount(),
                bonusText,
                rankCount.getPrize(),
                rankCount.getCount()
        );
    }
}
