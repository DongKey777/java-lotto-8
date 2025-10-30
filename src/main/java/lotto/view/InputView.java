package lotto.view;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class InputView {

    public static int readPurchaseMoney() {
        System.out.println("구입금액을 입력해 주세요.");
        String input = readLine();
        int amount = parseAmount(input);
        return amount;
    }

    public static String readWinningNumbers() {
        System.out.println("당첨 번호를 입력해 주세요.");
        return readLine();
    }

    public static String readBonusNumber() {
        System.out.println("보너스 번호를 입력해 주세요.");
        return readLine();
    }

    private static int parseAmount(String input) {
        return Integer.parseInt(input);
    }
}
