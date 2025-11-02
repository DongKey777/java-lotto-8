package lotto.view;

import java.util.List;
import java.util.stream.Collectors;
import lotto.dto.LottoRankCount;

public class OutputView {

    public static void printIssueLottoCount(int count) {
        System.out.println("\n" + count + "개를 구매했습니다.");
    }

    public static void printLotto(List<Integer> numbers) {
        String formattedNumbers = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println(formattedNumbers);
    }

    public static void printWinningStatistics(List<LottoRankCount> lottoRankCounts, double profit) {
        System.out.println("\n당첨 통계");
        System.out.println("---");

        for (LottoRankCount rankCount : lottoRankCounts) {
            printRankCount(rankCount);
        }

        System.out.println("총 수익률은 " + String.format("%.1f", profit) + "%입니다.");
    }

    private static void printRankCount(LottoRankCount rankCount) {
        String bonusText = rankCount.hasBonus() ? ", 보너스 볼 일치 " : " ";
        System.out.printf("%d개 일치%s(%,d원) - %d개%n",
                rankCount.getMatchCount(),
                bonusText,
                rankCount.getPrize(),
                rankCount.getCount()
        );
    }
}
