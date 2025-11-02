package lotto.view;

import static camp.nextstep.edu.missionutils.Console.readLine;
import static lotto.constants.ErrorMessage.INVALID_INPUT_EMPTY;
import static lotto.constants.ErrorMessage.INVALID_INPUT_NULL;
import static lotto.constants.ErrorMessage.INVALID_INPUT_NUMBER;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {
    public static final String REQUEST_PURCHASE_MONEY = "구입금액을 입력해 주세요.";
    public static final String REQUEST_WINNING_NUMBERS = "\n당첨 번호를 입력해 주세요.";
    public static final String REQUEST_BONUS_NUMBER = "\n보너스 번호를 입력해 주세요.";

    public static int readPurchaseMoney() {
        System.out.println(REQUEST_PURCHASE_MONEY);
        String input = readLine();
        validateInput(input);
        return parseAmount(input);
    }

    public static List<Integer> readWinningNumbers() {
        System.out.println(REQUEST_WINNING_NUMBERS);
        String input = readLine();
        validateInput(input);
        return parseWinningNumbers(input);
    }

    public static int readBonusNumber() {
        System.out.println(REQUEST_BONUS_NUMBER);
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
            throw new IllegalArgumentException(INVALID_INPUT_NUMBER);
        }
    }

    private static int parseAmount(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_INPUT_NUMBER);
        }
    }

    private static void validateInput(String input) {
        validateNullInput(input);
        validateEmptyInput(input);
    }

    private static void validateNullInput(String input) {
        if (input == null) {
            throw new IllegalArgumentException(INVALID_INPUT_NULL);
        }
    }

    private static void validateEmptyInput(String input) {
        if (input.isEmpty()) {
            throw new IllegalArgumentException(INVALID_INPUT_EMPTY);
        }
    }
}
