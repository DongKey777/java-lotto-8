package lotto.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    public static int readPurchaseMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = readLine();
        validateInput(input);
        return parseAmount(input);
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println("\n당첨 번호를 입력해 주세요.");
        String input = readLine();
        validateInput(input);
        return parseWinningNumbers(input);
    }

    public static int readBonusNumber() {
        System.out.println("\n보너스 번호를 입력해 주세요.");
        String input = readLine();
        validateInput(input);
        return parseAmount(input);
    }

    private static List<Integer> parseWinningNumbers(String input) {
        try {
            return Arrays.stream(input.split(","))
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }

    }

    private static int parseAmount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    private static void validateInput(String input) {
        validateNullInput(input);
        validateEmptyInput(input);
    }

    private static void validateNullInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException("[ERROR] 입력은 null 이 될 수 없습니다.");
        }
    }

    private static void validateEmptyInput(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 입력은 빈 문자열이 될 수 없습니다.");
        }
    }

}
