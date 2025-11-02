package lotto.domain;

public class WinningNumbers {
    private final Lotto winningNumbers;
    private final int bonusNumber;

    public WinningNumbers(Lotto winningNumbers, int bonusNumber) {
        validateDuplicateNumbers(winningNumbers, bonusNumber);
        this.winningNumbers = winningNumbers;
        this.bonusNumber = bonusNumber;
    }

    public Rank checkRank(Lotto lotto) {
        int matchCount = winningNumbers.countMatches(lotto);
        boolean hasBonus = lotto.contains(bonusNumber);
        return Rank.of(matchCount, hasBonus);
    }

    private void validateDuplicateNumbers(Lotto winningNumbers, int bonusNumber) {
        if (winningNumbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }
}
