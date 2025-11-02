package lotto.domain;

import static lotto.constants.LottoNumbers.MAX_NUMBER;
import static lotto.constants.LottoNumbers.MIN_NUMBER;

public class WinningNumbers {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningNumbers(Lotto winningNumbers, int bonusNumber) {
        validate(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Rank checkRank(Lotto lotto) {
        int matchCount = winningNumbers.countMatches(lotto);
        boolean hasBonus = lotto.contains(bonusNumber);
        return Rank.of(matchCount, hasBonus);
    }

    private void validate(Lotto winningNumbers, int bonusNumber) {
        validateBonusNumber(bonusNumber);
        validateDuplicateNumbers(winningNumbers, bonusNumber);
    }

    private void validateDuplicateNumbers(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    private void validateBonusNumber(int bonusNumber) {
        if (bonusNumber > MAX_NUMBER || bonusNumber < MIN_NUMBER) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 1부터 45 사이의 숫자여야 합니다.");
        }
    }
}
