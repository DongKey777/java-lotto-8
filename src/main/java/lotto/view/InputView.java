package lotto.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    public static int readPurchaseMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = readLine();
        int amount = parseAmount(input);
        return amount;
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        String input = readLine();
        List<Integer> winningNumbers = parseWinningNumbers(input);
        return winningNumbers;
    }

    public static int readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        String number = readLine();
        return parseAmount(number);
    }

    private static List<Integer> parseWinningNumbers(String input) {
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
    }

    private static int parseAmount(String input) {
        return Integer.parseInt(input);
    }
}
