package lotto.view;

import java.util.List;
import java.util.stream.Collectors;

public class OutputView {

    public static void printLotto(List<Integer> numbers) {
        String formattedNumbers = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]"));

        System.out.println(formattedNumbers);
    }
}
